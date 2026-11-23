// Editable design exploration; run through the Figma Plugin API, not in the app.
const source = await figma.getNodeByIdAsync('30:389');
// Imported library node IDs are transient: resolve keys in the same call that uses them.
const keys = await figma.importComponentSetByKeyAsync('f0b1c4b102ef7a92948e98a6a55ce63cf72fd045');
const sheets = await figma.importComponentSetByKeyAsync('a3ecc23623bce0c4cf795c2c2efb64323cdbce44');
const keypad = keys.children.find(n => n.name === 'Configuration=Keypad, Style=Portrait');
const sheetMaster = sheets.children.find(n => n.name === 'Modal=False');
const modalMaster = sheets.children.find(n => n.name === 'Modal=True');
const fonts = new Map();
for (const root of [source, keypad]) for (const t of root.findAllWithCriteria({types:['TEXT']}))
  for (const s of t.getStyledTextSegments(['fontName'])) fonts.set(JSON.stringify(s.fontName),s.fontName);
for (const f of [...fonts.values(), {family:'Roboto',style:'Medium'}, {family:'Noto Sans JP',style:'Regular'}]) await figma.loadFontAsync(f);
const low = await figma.variables.importVariableByKeyAsync('6617aba8d57dd26a9ead2bd7e7be9f1f1c5c1e6f');
const outline = await figma.variables.getVariableByIdAsync('VariableID:62f3600b56f0544c7c806efc996e3a710e7c4314/57299:22417');
const seed = await figma.getNodeByIdAsync('I30:401;12:187');
function paint(v){ return figma.variables.setBoundVariableForPaint({type:'SOLID',color:{r:0,g:0,b:0}},'color',v); }
function stack(name,w,gap=8){const f=figma.createAutoLayout('VERTICAL');f.name=name;f.resize(w,100);f.primaryAxisSizingMode='AUTO';f.counterAxisSizingMode='FIXED';f.itemSpacing=gap;f.fills=[];return f;}
function text(parent,value,w,size=14,jp=false){const t=seed.clone();parent.appendChild(t);t.name=value.slice(0,50);t.fontName={family:jp?'Noto Sans JP':'Roboto',style:'Regular'};t.fontSize=size;t.lineHeight={unit:'PIXELS',value:size+6};t.textAlignHorizontal='LEFT';t.textAutoResize='HEIGHT';t.resize(w,24);t.characters=value;t.textAutoResize='HEIGHT';return t;}
function button(parent,label,w){const b=source.findOne(n=>n.type==='INSTANCE'&&n.name==='Back').clone();parent.appendChild(b);b.setProperties({'Label text#58650:0':label});b.resize(w,40);b.name=label;return b;}
function panel(name,w){const p=stack(name,w,4);p.fills=[paint(low)];p.cornerRadius=12;p.paddingTop=12;p.paddingBottom=12;p.paddingLeft=12;p.paddingRight=12;p.strokes=[paint(outline)];p.strokeWeight=1;return p;}
function keyboard(phone){const k=keypad.createInstance();phone.appendChild(k);k.name='System keyboard · illustrative kana layout';k.rescale(390/412);k.x=0;k.y=844-k.height;const kana={'1':'あ','2':'か','3':'さ','4':'た','5':'な','6':'は','7':'ま','8':'や','9':'ら','0':'わ'};for(const t of k.findAllWithCriteria({types:['TEXT']})){if(kana[t.characters]){t.fontName={family:'Noto Sans JP',style:'Regular'};t.characters=kana[t.characters];}else if(/^[A-Z]+$/.test(t.characters))t.visible=false;}return k;}
const board=stack('06 · Grammar · design options',1752,24);figma.currentPage.appendChild(board);board.x=2100;board.y=1344;board.paddingTop=32;board.paddingBottom=32;board.paddingLeft=32;board.paddingRight=32;board.fills=[paint(low)];board.cornerRadius=20;
text(board,'Grammar · choose an approach',1688,28);
text(board,'Optional explanations for the current phrase. Same example in every option: 抱えた → 女性に.',1688,16);
const row=figma.createAutoLayout('HORIZONTAL');board.appendChild(row);row.name='Compare · entry / A / B / C';row.fills=[];row.itemSpacing=32;row.resize(1688,1060);row.primaryAxisSizingMode='AUTO';row.counterAxisSizingMode='AUTO';
const options=[
 ['Start · Grammar closed','Tap the word or Grammar. Notes never open automatically.','entry'],
 ['A · Quick note · recommended','One short explanation. Tap the word again to close. Keyboard stays available.','quick'],
 ['B · Expand the word','More detail inside the word card. Keyboard is hidden while reading.','expanded'],
 ['C · Full context sheet','A focused explanation with the whole sentence. Keyboard is hidden.','sheet']
];
const refs=[];
for(const [heading,note,kind] of options){
 const col=stack(heading,390,12);row.appendChild(col);const label=text(col,heading,390,20);label.fontName={family:'Roboto',style:'Medium'};
 const desc=text(col,note,390,14);desc.textAutoResize='NONE';desc.resize(390,60);
 const phone=source.clone();col.appendChild(phone);phone.name=heading+' / screen';phone.layoutMode='NONE';phone.resize(390,844);phone.clipsContent=true;
 const body=phone.children[0];body.name='Typing content';body.itemSpacing=10;body.paddingTop=12;body.paddingBottom=12;body.primaryAxisSizingMode='AUTO';
 const title=body.children.find(n=>n.type==='TEXT'&&n.fontSize===24);title.characters='雨の駅で';title.fontSize=20;title.lineHeight={unit:'PIXELS',value:28};
 body.children.find(n=>n.type==='TEXT'&&n.fontSize===18).remove();
 const carousel=body.findOne(n=>n.type==='INSTANCE'&&n.name==='Centered word carousel');
 carousel.setProperties({'Previous word#12:0':'荷物を','Current word#12:1':'抱えた','Next word#12:2':'女性に','Translation#12:3':'carrying','Reading#12:4':'かかえた'});
 carousel.resize(350,116);carousel.paddingTop=12;carousel.paddingBottom=12;
 const center=carousel.children[1];center.resize(166,92);center.itemSpacing=4;
 for(const t of center.children)if(t.type==='TEXT'){const h=t.name==='Current Japanese word'?40:22;t.lineHeight={unit:'PIXELS',value:h};t.resize(166,h);}
 const input=body.findOne(n=>n.type==='INSTANCE'&&n.name==='Japanese text input');
 if(kind==='entry'||kind==='sheet'){
  const g=button(body,'Grammar',350);body.insertChild(body.children.indexOf(input),g);
 }else if(kind==='quick'){
  const p=panel('Quick grammar note',350);text(p,'抱える → 抱えた',326,18,true);text(p,'た-form · describes 女性\nHere it means “carrying (luggage)”.',326,14);body.insertChild(body.children.indexOf(input),p);
 }else{
  const expanded=stack('Word card · expanded grammar',350,0);expanded.cornerRadius=12;expanded.clipsContent=true;expanded.fills=carousel.fills;const index=body.children.indexOf(carousel);body.insertChild(index,expanded);expanded.appendChild(carousel);
  const details=stack('Grammar explanation',350,10);details.paddingLeft=16;details.paddingRight=16;details.paddingTop=16;details.paddingBottom=16;expanded.appendChild(details);
  text(details,'抱える · to hold / carry',318,18,true);text(details,'Verb · た-form',318,14);text(details,'抱えた describes the following noun, 女性. Here it means a woman carrying something.',318,15);text(details,'荷物を抱えた女性に\n“to the woman carrying luggage”',318,16,true);button(details,'Close grammar',318);
  text(body,'荷物を抱えた女性に道を聞いた。',350,16,true);
 }
 if(kind==='entry'||kind==='quick')keyboard(phone);
 if(kind==='sheet'){
  const scrim=modalMaster.children.find(n=>n.name==='Scrim').clone();phone.appendChild(scrim);scrim.resize(390,844);scrim.x=0;scrim.y=0;scrim.name='Modal scrim';
  const sheet=sheetMaster.createInstance();phone.appendChild(sheet);sheet.resize(390,520);sheet.x=0;sheet.y=324;sheet.name='Material bottom sheet · grammar';
  const content=stack('Grammar sheet content',342,12);phone.appendChild(content);content.x=24;content.y=412;
  text(content,'抱えた',342,28,true);text(content,'かかえた · carrying',342,16,true);text(content,'Dictionary form',342,12);text(content,'抱える · to hold / carry',342,20,true);text(content,'Form in this sentence',342,12);text(content,'た-form · describes 女性',342,16,true);text(content,'The form connects the verb to the following noun. Here, it describes the woman as carrying luggage.',342,15);text(content,'荷物を抱えた女性に道を聞いた。',342,16,true);text(content,'I asked the woman carrying luggage for directions.',342,14);button(content,'Return to typing',342);
 }
 refs.push({kind,phone:phone.id,column:col.id});
}
text(board,'Proposed behavior: timer keeps running. If a note reveals help that is still hidden, treat it as hint use for recall points. Closing a note restores the draft.',1688,14);
text(board,'Keyboard is an editable schematic based on the Material placement asset. The user keeps their own system keyboard.',1688,12);
figma.viewport.scrollAndZoomIntoView([board]);
return {boardId:board.id,options:refs,createdNodeIds:[board.id,...board.findAll(()=>true).map(n=>n.id)],mutatedNodeIds:[],bounds:{w:board.width,h:board.height}};
