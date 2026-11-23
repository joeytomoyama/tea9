# tea9 · Offline text catalogue

70 authored texts plus the original 11 stories are bundled in the Android app.

- 30 texts were added in version 1.8: five per tier.
- Very basic is a mostly kana introduction, with a small set of elementary kanji. The internal N6 key is retained for compatibility.
- N5–N1 are approximate editorial reading levels, not JLPT certification.
- All texts include manually authored chunks, contextual hiragana and English hints. No network or runtime tokenizer is needed.
- Existing text IDs and bookmark chunk boundaries are preserved. Earlier starter texts now use simpler written forms.
- `annotated-stories.json` is the source for `tools/generate_story_catalogue.py`; `difficulty-drafts.json` independently stores each full text for validation.
- `annotations/expansion-1.8.txt` records the 30 new texts in editable text/reading/meaning form. Older annotation files and the Figma draft board describe the previous batch.
- This expansion changes the Android catalogue. The earlier Figma draft board still contains the original 30 drafts.

## Very basic

### はじめまして · First greetings

94 characters · `first-greetings`

はじめまして。わたしはあきです。にほんごをべんきょうします。これはわたしのノートです。ここになまえをかきます。あなたのなまえはなんですか。ゆっくりおしえてください。よろしくおねがいします。

### ゆっくりかこう · Let's type slowly

79 characters · `typing-first-steps`

まず、「あ」をかきます。つぎは「い」です。「あい」とかけました。こんどは「ねこ」とかきます。ねこはすきですか。いそがなくてもいいです。すこしずつかきましょう。

### つくえの上 · On the desk

76 characters · `desk-things`

つくえの上にペンがあります。ノートもあります。ペンはあおいです。ノートはしろいです。わたしはペンをもちます。ノートに一つまるをかきます。つぎは二つです。

### あめのおと · The sound of rain

71 characters · `rain-sounds`

あめです。ぽつぽつとおとがします。まどのそとをみます。ねこがいます。ねこはいえにはいります。わたしもなかにいます。あたたかいおちゃをのみます。

### みじかいおてがみ · A little letter

87 characters · `tiny-postcard`

ゆきさんへ。おげんきですか。わたしはげんきです。きょうはうみをみました。あおくて、きれいでした。ちいさいかいもありました。またいっしょにいきたいです。では、またね。あきより。

### あさの水 · Morning water

210 characters · `morning-water`

あさです。わたしは水をのみます。水はつめたいです。はははおちゃをのみます。ちちもおちゃをのみます。テーブルの上にパンがあります。わたしはパンを一つたべます。おとうとは二つたべます。きょうは日よう日です。がっこうはありません。そとはいいてんきです。わたしとおとうとはそとにでます。しろいねこがいます。ねこは小さいです。おとうとはねこをみます。わたしもみます。ねこは木の下にいます。わたしたちはねこに「おはよう」といいます。

### しろいねこ · The white cat

200 characters · `white-cat`

いえのまえにしろいねこがいます。ねこは小さいです。目はあおいです。わたしはねこのそばにすわります。ねこはわたしをみます。わたしは「こんにちは」といいます。ねこはわたしの手をみます。おとうともそとにでます。おとうとはねこがすきです。二人でねこをみます。ねこは木の下にいきます。そこはすずしいです。わたしたちも木の下にいきます。ねこはそこでねます。わたしたちは小さいこえではなします。きょうはいい日です。

### がっこうへのみち · The way to school

216 characters · `way-to-school`

わたしはしちじにおきます。パンをたべます。水をのみます。はちじにいえをでます。ともだちもいえをでます。ともだちのいえはわたしのいえのとなりです。二人でがっこうにいきます。みちのみぎに大きい木があります。ひだりに小さい川があります。川の水はきれいです。あかいはなもあります。わたしたちは川をみます。がっこうは川のむこうです。がっこうのまえにせんせいがいます。わたしたちは「おはようございます」といいます。せんせいはわたしたちをみます。

### あかいはな · The red flower

225 characters · `red-flower`

きょうはははのたんじょう日です。わたしはおとうととみせにいきます。みせにははながたくさんあります。あかいはなとしろいはながあります。はははあかいはながすきです。わたしはあかいはなを三つかいます。おとうとはしろいはなを一つかいます。二人でいえにかえります。はははいえにいます。わたしたちはははにはなをあげます。ははは「ありがとう」といいます。ははははなをテーブルの上におきます。ちちもはなをみます。みんなでごはんをたべます。わたしはとてもうれしいです。

### 日よう日のこうえん · Sunday in the park

206 characters · `sunday-park`

日よう日です。わたしとちちはこうえんにいきます。こうえんはいえのちかくです。大きい木が五つあります。木の下に人がいます。こどももたくさんいます。わたしはちちとボールであそびます。ちちはボールをなげます。わたしはボールをとります。小さいこもきます。三人であそびます。とてもたのしいです。じゅうにじです。わたしはおなかがすいています。ちちといえにかえります。いえではははがごはんをつくります。わたしは手をあらいます。

## Around N5

### 朝のパン屋 · The morning bakery

187 characters · `morning-bakery`

日曜日の朝、私は母とパン屋へ行きました。店は家から歩いて十分です。店の中にはパンがたくさんありました。私は丸いパンを二つ買いました。母は長いパンを一つ買いました。店の人は小さいパンも一つくれました。外は少し寒かったです。私たちは家に帰って、温かいお茶を飲みました。父と妹もテーブルに来ました。みんなでパンを食べました。小さいパンは妹のパンになりました。妹はとても喜びました。

### 駅で会う日 · Meeting at the station

182 characters · `meeting-station`

土曜日、私は友達と駅で会いました。十時に会いますから、九時半に家を出ました。駅の前には人がたくさんいました。友達はまだいませんでした。私は本を読んで待ちました。十分後に友達が来ました。友達は青いかばんを持っていました。私たちは近くの店で昼ご飯を食べました。それから公園に行きました。公園の花はとてもきれいでした。二人で写真を撮りました。来週もこの公園に来たいです。

### 新しいノート · A new notebook

188 characters · `new-notebook`

学校の帰りに、新しいノートを買いました。店には赤いノートと青いノートがありました。私は青いノートを買いました。家に帰って、一番上に名前を書きました。次に、今日の天気を書きました。その下に、小さい犬の絵を描きました。私は毎日このノートに日本語を書きたいです。今日は三つの言葉を書きました。母は私のノートを見て、「いいですね」と言いました。明日は何を書きますか。今から楽しみです。

### 川の魚 · Fish in the river

184 characters · `river-fish`

昨日は暑い日でした。私は兄と川へ行きました。川は山の近くにあります。家から自転車で三十分でした。川の水はとてもきれいでした。小さい魚がたくさんいました。兄は魚の写真を撮りました。私は木の下でお弁当を食べました。兄も来て、一緒に食べました。それから二人で川の近くを歩きました。白い鳥もいました。帰る前に、もう一度魚を見ました。魚はまだ同じ所にいました。楽しい一日でした。

### 友達のカレー · My friend’s curry

190 characters · `friends-curry`

金曜日の夜、友達が私の家に来ました。一緒にカレーを作りました。私は野菜を洗いました。友達は肉を小さく切りました。友達は料理が上手です。私はあまり上手ではありません。友達に聞いて、ゆっくり作りました。七時にカレーができました。少し辛かったですが、とてもおいしかったです。二人でたくさん食べました。食べた後で、お皿を洗いました。次は私が友達の家へ行きます。また一緒に料理をしたいです。

### 小さなはち · The little plant pot

96 characters · `balcony-seeds`

まどの近くに小さなはちがあります。先週、ここに花のたねをまきました。毎朝、水を少しあげます。今日は小さなはが二つ出ていました。まだ花はありません。何色の花がさきますか。毎日見るのが楽しみです。

### たんじょう日の手紙 · A birthday invitation

100 characters · `birthday-invitation`

けんさんへ。来週の土曜日はわたしのたんじょう日です。午後二時に家に来ませんか。いっしょにケーキを作りたいです。いちごをたくさん買います。弟も手伝います。駅から家まで歩いて五分です。返事を待っています。

### 雪の日 · A snowy day

97 characters · `first-snowball`

朝、外が白くなっていました。夜に雪がふったのです。わたしはあたたかいふくを着て、外へ出ました。妹と雪を丸くしました。小さい雪だるまができました。目には石を使いました。昼には少し小さくなりました。

### お茶の時間 · Time for tea

97 characters · `tea-for-two`

父は毎日お茶を飲みます。今日はわたしがいれました。まず、お湯をわかしました。つぎに、急須にお茶の葉を入れました。お湯を入れて、少し待ちました。父と二人で飲みました。いつもよりおいしく感じました。

### 電車からのはがき · A postcard from the train

103 characters · `night-train-postcard`

お母さんへ。今、電車に乗っています。まどから山が見えます。川もあります。さっき、駅でおべんとうを買いました。魚が入っていて、おいしかったです。明日は海へ行きます。写真をたくさんとります。帰ったら見せますね。

## Around N4

### となりの庭 · The garden next door

195 characters · `neighbor-garden`

引っ越してから、隣の人と話したことがありませんでした。ある朝、庭で花を植えていると、隣のおばあさんが声をかけてくれました。水は夕方にもあげたほうがいいそうです。私は花を育てるのが初めてだったので、とても助かりました。その日から、庭で会うたびに少し話すようになりました。先週、最初の花が咲きました。おばあさんに見せると、自分のことのように喜んでくれました。今度は一緒に野菜を育ててみたいです。

### 図書館の本 · The library book

195 characters · `library-book`

図書館で借りた本を、返す日までに読み終わることができませんでした。仕事が忙しくて、夜はすぐに寝てしまったからです。返しに行くと、図書館の人が、次に借りる人はいないと教えてくれました。もう一週間借りてもいいそうです。私はうれしくなって、その夜はテレビをつけずに本を読みました。最後のページまで読んだとき、外はもう明るくなっていました。少し眠かったですが、最後まで読むことができてよかったです。

### 雨の日の約束 · A rainy-day promise

191 characters · `rainy-promise`

友達と山へ行く約束をしていましたが、朝から雨が降っていました。出かけるのをやめようと思って電話すると、友達はもうお弁当を作っていました。そこで、私の家で一緒に食べることにしました。机の上にお弁当を並べて、窓から雨を見ながら食べました。友達は卵焼きの作り方も教えてくれました。山へは行けませんでしたが、いつもより長く話すことができました。晴れたらまたお弁当を持って出かけるつもりです。

### 自転車のかぎ · The bicycle key

196 characters · `bicycle-key`

買い物が終わって自転車に乗ろうとしたら、かぎがありませんでした。かばんの中を何度も探しましたが、見つかりません。困っていると、店の人が小さい箱を持ってきました。中には、だれかが届けてくれたかぎが入っていました。私のかぎでした。野菜を選んでいるときに落としたようです。私は店の人にお礼を言いました。帰る前に、かぎをかばんの小さいポケットに入れました。これからはいつも同じ所に入れようと思います。

### 祖父との電話 · A call with Grandfather

193 characters · `grandfather-call`

祖父は一人で住んでいます。私は毎週日曜日に電話をかけるようにしています。昨日は、祖父が昔の写真を見つけたと言いました。電話では見えないので、送ってもらうことにしました。今日届いた写真には、若い祖父と小さい父が写っていました。二人とも同じ顔で笑っています。私はその写真を父に見せました。父は懐かしそうに、海へ行った日のことを話してくれました。来月は二人で祖父の家を訪ねたいと思っています。

### コップの外の水 · Water outside the glass

105 characters · `ice-on-a-glass`

冷たい水をコップに入れると、外側にも水がつくことがあります。水がもれたわけではありません。空気の中にある水分が、冷たいコップで冷やされて水のつぶになるのです。暑い日に飲み物を用意したら、外側も見てみてください。

### 本をありがとう · Thank you for the book

113 characters · `library-thank-you`

田中さんへ。先月貸してくれた本を、やっと読み終わりました。初めは難しそうだと思いましたが、読むうちに続きが気になって、毎晩開くようになりました。特に最後の手紙が好きです。今度会うときに返します。よかったら、感想も話しましょう。

### 市場で買ったもの · What I bought at the market

113 characters · `market-mistake`

旅行先の市場で、見たことのない野菜を買いました。果物だと思って、そのまま食べようとしたのです。宿の人がそれを見て、火を通したほうがいいと教えてくれました。一緒にスープを作ることになりました。名前だけでなく、食べ方も覚えました。

### 町の鳥を見よう · Watching birds in town

106 characters · `birds-in-town`

遠くへ行かなくても、鳥を見ることはできます。近くの公園にもいろいろな鳥が来ます。朝、静かに歩いて、声を聞いてみましょう。見つけたら、少し離れて見てください。追いかけないで、何をしているか待ってみるのも楽しいです。

### 修理の日のお知らせ · A repair day notice

104 characters · `repair-cafe-note`

今度の日曜日、集会所で修理の会を開きます。ボタンが取れた服などを持ってきてください。道具はこちらで用意します。初めての方も大丈夫です。一緒に直し方を考えましょう。直せない物もありますが、まずは見せてください。

## Around N3

### 遠回りの帰り道 · The longer way home

186 characters · `longer-way-home`

いつもの道が工事中だったため、駅から遠回りして帰ることになった。疲れていたので面倒に感じたが、知らない通りを歩くうちに、小さな本屋を見つけた。店先には、子どもの頃に何度も読んだ本が並んでいた。思わず手に取ると、忘れていた場面が次々に浮かんできた。私は一冊買って、近くのベンチで少しだけ読んだ。家に着く時間は遅くなった。それでも、いつもより何かを失ったような気はしなかった。

### 声のない朝 · A quiet morning

187 characters · `quiet-morning`

朝起きると、風邪で声がほとんど出なくなっていた。その日に限って、会社で新しい計画を説明する予定だった。休もうか迷ったが、資料だけでも届けることにした。同僚に事情を伝えると、代わりに説明を引き受けてくれた。私は隣に座って、必要な数字を紙に書いた。説明は思ったより順調に進んだ。帰り際、同僚は、いつも助けてもらっているからと言った。一人で全部しなくてもいいのだと、少し安心した。

### 小さな交換 · A small exchange

186 characters · `small-exchange`

使わなくなった物を交換する会が、近所の広場で開かれた。私は、何年も棚に置いたままの花瓶を持っていった。気に入っていたが、花を買う習慣がなく、使う機会がなかった。若い女性がその花瓶を選び、代わりに手作りの石けんをくれた。石けんには、庭で育てた花が使われているそうだ。帰って包みを開くと、部屋に優しい香りが広がった。知らない人の生活と、自分の生活が少しつながったように感じた。

### 初めての当番 · My first turn

187 characters · `first-duty`

町の掃除当番になり、日曜日の朝に集まることになった。参加するのは初めてで、知っている人もいなかった。少し緊張しながら行くと、同じ建物に住む人が声をかけてくれた。二人で落ち葉を集めるうちに、普段の買い物や好きな店の話になった。掃除は一時間ほどで終わったが、その後もしばらく話していた。面倒だと思っていた当番が、町を知る機会になった。次に会ったら、自分から挨拶してみようと思う。

### 窓辺のラジオ · The radio by the window

187 characters · `window-radio`

料理をしながら、古いラジオをつけるようになった。画面を見なくていいので、手を止めずに聞くことができる。ある夜、番組で紹介された手紙が気になった。遠くに住む友人に、長い間連絡できずにいる人の話だった。私にも、返事をしないままの友人がいた。料理ができた後、短いメッセージを送ってみた。数分後に返事が届き、週末に電話する約束をした。何気なく聞いていた声が、私の背中を押してくれた。

### 物を借りる図書館 · A library of things

111 characters · `library-of-things`

本だけでなく、道具を貸す図書館があったらどうだろう。年に一度しか使わない物を、全員が買う必要はないかもしれない。町の会議でそう提案すると、壊れた場合はどうするのかと聞かれた。便利さと責任を一緒に考える必要があると気づいた。

### 葉の色の変化 · Changing leaf colors

117 characters · `leaf-colors`

木の葉には、緑色の色素が含まれている。秋になると、その量が減り、黄色などが目立つようになる。赤い色素が作られる木もある。ただし、すべての木が同じように変わるわけではない。いつもの散歩道で、一本ずつ比べてみると、秋の景色が違って見える。

### 来年の自分へ · To myself next year

121 characters · `future-self-letter`

来年の私へ。今の私は、新しい仕事にまだ慣れていません。失敗すると、向いていないのではと考えてしまいます。でも今日、初めて一人でできた仕事がありました。小さなことですが、忘れたくありません。この手紙を読むころ、今より自分に優しくなっていますか。

### 夜のパン屋 · The nighttime bakery

113 characters · `midnight-bakery-cat`

閉店後のパン屋から、小さな音がした。忘れ物を取りに戻った店員は、裏口にねこが座っているのを見つけた。首輪には電話番号が書かれていた。連絡すると、隣の花屋が迎えに来た。ねこは毎晩、店の前を通るらしい。今日は散歩が長すぎたようだ。

### 地図の向き · Which way is the map facing?

107 characters · `map-at-the-station`

駅前の地図を見て、道を間違えた。上が北だと思い込んでいたが、その地図は見る人の正面が上になるように作られていた。実際の景色と比べるには便利だが、慣れた読み方が通じなかった。次からは、まず方角の印を確かめようと思う。

## Around N2

### 閉店前の明かり · The light before closing

187 characters · `closing-photo-studio`

商店街の写真館が、今月限りで店を閉めることになった。最後に家族写真を撮ってもらおうと訪れると、入口には昔の町の写真が飾られていた。店主によれば、建物だけでなく、そこに暮らす人の表情を残したかったという。私は写真を眺めるうちに、店を失うことは、町が記憶の置き場所を一つ失うことでもあると気づいた。撮影後、店主は照れたように笑った。その姿も残したくて、今度は私がカメラを向けた。

### 空席の理由 · The empty seat

194 characters · `empty-seat`

毎朝同じバスに乗る男性を、しばらく見かけなくなった。名前も知らず、挨拶さえ交わしたことがない。それなのに、いつもの席が空いていると落ち着かなかった。数週間後、男性は杖をついて乗ってきた。迷った末に声をかけると、足をけがしていたのだと教えてくれた。気にかけてもらっていたとは思わなかった、と男性は笑った。無関心だと思っていた毎日の中にも、まだ言葉になっていないつながりがあるのかもしれない。

### 完成しない地図 · The unfinished map

193 characters · `unfinished-map`

町の魅力を紹介する地図を、住民で作ることになった。名所を載せれば十分だと思っていたが、集まった意見は予想以上に違っていた。夕焼けが見える階段や、雨の日に音が変わる橋など、観光案内にはない場所ばかりだった。すべてを収めるわけにはいかず、話し合いは長引いた。結局、余白を残して配ることにした。受け取った人が自分の大切な場所を書き足せるように。完成させないことにも意味があると、初めて思った。

### 修理を待つ椅子 · The chair awaiting repair

189 characters · `chair-repair`

祖母の家を片付けていると、脚の折れた椅子が出てきた。処分するつもりで運び出したが、座面の裏に小さな日付を見つけた。父が生まれた年だった。祖父が家族のために作った物だと知り、簡単には手放せなくなった。修理代は新しい椅子を買うより高かった。それでも職人に預けることにした。戻ってきた椅子には傷が残っていたが、私はむしろ安心した。使えるようにすることと、古さを消すことは同じではない。

### 予定のない午後 · An afternoon without plans

185 characters · `unplanned-afternoon`

出張先での打ち合わせが急に中止になり、帰りの列車まで時間が空いた。仕事を進めるべきだと思いながらも、川沿いを歩くことにした。ベンチでは、子どもが石を並べて小さな町を作っていた。何を作っているのか尋ねると、まだ分からないという。目的を決めずに手を動かす姿を、私はしばらく眺めた。何かの役に立つ時間ばかり求めていたのかもしれない。列車では資料を開かず、窓の外を見て過ごした。

### 暗さを残す · Keeping some darkness

135 characters · `urban-darkness`

街灯が増えれば、夜道は歩きやすくなる。一方で、明かりが多ければよいとは限らない。窓に差し込む光や、星の見えにくさを気にする人もいる。照らす場所と時間を見直すことで、必要な明るさを保ちながら暗さも残せるかもしれない。夜をどう照らすかは、何を大切にするかという問いでもある。

### 待つという調理 · Cooking by waiting

129 characters · `fermentation-time`

パン生地をこね終えると、しばらく待つ時間がある。酵母が糖を利用し、生み出した気体が生地を膨らませる。同じ材料でも、温度や時間によって仕上がりは変わる。時計だけを頼りにせず、生地の様子を見ることが大切だという。何もしないように見える時間にも、料理は進んでいる。

### 先生への近況 · News for my old teacher

130 characters · `letter-to-old-teacher`

先生、お元気でいらっしゃいますか。卒業してから十年が過ぎました。最近、後輩に仕事を教える立場になり、先生の言葉を思い出します。答えを急いで渡すより、考える時間を渡しなさい。当時は遠回りに感じましたが、今なら少し分かる気がします。いつか直接お礼を伝えに伺います。

### 町の音を集める · Collecting the sounds of a town

126 characters · `sound-archive`

町の記録といえば、写真を思い浮かべる人が多い。私は音を残すことにした。朝の市場、古い踏切、雨の落ちる屋根。録音を聞き返すと、その場の空気まで戻ってくる気がする。ただ、人の会話が入る場合は、公開してよいか確認している。残したい気持ちだけでは決められない。

### 星を待つ夜 · Waiting for the stars

124 characters · `lost-comet`

流れ星を見ようと、友人と山へ向かった。ところが、着いたころには雲が空を覆っていた。予報を信じた自分を責めていると、友人が温かい飲み物を差し出した。星がなくても、こんなにゆっくり話せる夜は久しぶりだと言う。帰り道、何も見られなかったとは思わなかった。

## Around N1

### 余白の記録 · A record of what was left unsaid

200 characters · `blank-record`

資料館の整理を手伝っていた私は、日付だけが記された日記を見つけた。記述がない以上、展示には向かないと判断しかけたが、担当者は即座に退けようとはしなかった。書かなかったのか、書けなかったのか。その違いを確かめる術はない。それでも、余白を無意味と見なすのは、読む側の都合にほかならないという。私は解説文を書き直した。分からないことを分からないまま残す。その慎重さもまた、過去に向き合う責任なのだと思った。

### 橋を残す条件 · The terms for keeping the bridge

183 characters · `bridge-conditions`

老朽化した橋の撤去をめぐり、説明会は紛糾した。安全性を優先すべきだという主張に異論はない。とはいえ、費用だけを根拠に存続の是非を決めてよいのか。住民の一人が、橋を渡らなければ買い物に行けない人の存在を指摘した。議論はようやく、構造物から暮らしへと移った。私は議事録にその転換を書き留めた。何を残すかを問うには、まず誰の生活が見落とされているかを問わなければならない。

### 翻訳の一行 · A line in translation

189 characters · `translated-line`

友人に頼まれた手紙の翻訳で、私は一行だけ筆が止まった。直訳すれば意味は通る。だが、それでは書き手のためらいまで断定に変わってしまう。自然な文章に整えるほど、元の声から遠ざかる気がした。迷った末、私は少し不器用な言い回しを残した。友人は読み終えると、いかにも父らしいと笑った。伝わりやすさを追求するあまり、伝えるべき人を消してはならない。その一行は、私に仕事の限界と役割を教えた。

### 沈黙の議事録 · Minutes of a silence

188 characters · `silent-minutes`

会議の議事録を読み返し、私は妙な違和感を覚えた。反対意見は一つも記されていない。しかし、全員が賛成したわけではなかった。結論を急ぐ空気の中で、発言をのみ込んだ人がいたのだ。沈黙を同意と解釈すれば、記録は整う。だが、その整然さゆえに失われる事実もある。次の会議で、私は決定に至るまでの懸念も残すよう提案した。効率を損なうとの声もあったが、記録すべきなのは結論だけではないはずだ。

### 名前のない仕事 · The work without a name

188 characters · `unnamed-work`

展示会の準備が佳境に入った頃、担当者が倒れ、私は調整役を引き継ぐことになった。資料を見れば済むと思っていたが、連絡先の一覧だけでは何も進まなかった。相手ごとに異なる事情をくみ取り、頼む順番を変える。そうした判断の積み重ねが、予定を支えていたのである。無事に開幕した後、私は報告書の担当欄を書き直した。成果として数えにくいからといって、その働きが存在しなかったことにはならない。

### 展示の小さな札 · A small museum label

144 characters · `museum-label`

博物館の解説は、短ければ中立だとは限らない。限られた字数に何を収め、何を省くか。その選択には、すでに視点が含まれている。ある道具を進歩の証しと呼ぶ一方で、それによって失われた仕事には触れないこともある。札を読むとは、書かれた事実だけでなく、語られなかった背景にも目を向けることなのだろう。

### 種を託す · Entrusting seeds

132 characters · `seed-library`

地域で種を分け合う活動に参加した。小さな封筒には、品種名に加え、育てた人の覚え書きが添えられていた。日当たりや収穫の時期だけでなく、失敗した年の記録まである。受け取ったのは、単なる栽培の材料ではなかった。試行錯誤を次の季節へ託すという営みに、私も加わったのである。

### 遅れた返事 · The overdue reply

142 characters · `apology-without-excuses`

返事を書きかけては消すうちに、半年が過ぎてしまった。忙しかったのは事実だが、それを冒頭に置けば、弁解が手紙全体を支配してしまう。結局、私は謝罪の一文から書き始めた。許してほしいと求めるより先に、待たせた時間を認めたかった。封をしたとき、ようやく相手に向かって言葉を差し出せた気がした。

### 座れる町 · A town with places to sit

138 characters · `quiet-bench-design`

駅前の改修案には、人の流れを妨げない設計が求められていた。だが、立ち止まる必要のある人は、どこに身を置けばよいのか。休む場所を減らせば、図面上の動線は整うかもしれない。しかし、歩き続けられる身体だけを前提にした便利さは、誰にとっての便利さなのか。私は余白にベンチを描き足した。

### 辞書の余白 · The margins of a dictionary

133 characters · `dictionary-margins`

古い辞書を譲り受けた。定義の脇には、持ち主が出会ったらしい用例が細かく書き込まれていた。印刷された説明よりも、その不揃いな文字に長く目が留まった。言葉を知るとは、意味を一度覚えることではなく、使われる場面に出会い直すことなのかもしれない。私も鉛筆で一行を書き添えた。

## Kanji coverage

Run `python3 tools/audit_kanji_coverage.py --details` from the repository root
to see missing and underused kanji by level. The audit uses
[the curated list](../kanji/core-v1.json) and counts written occurrences in
practice chunks, including repeats. It includes the original Kotlin stories
and the authored JSON catalogue. Each level targets its own introductions
plus earlier introductions, and Very basic has no required inventory.
Suggested words and readings can guide writing. Any natural written use counts.

The first expansion (already present when issue #3 began) added one story per
level and established the issue baseline. This follow-up adds another story per
level: a school holiday, a summer classroom, a family welcome at a harbor,
a winter workshop, and a textile conservation account. Each has contextual
hiragana, English hints, and manually selected typing chunks. No earlier story
or chunk boundary changes; Very basic remains unchanged.

| Level | Targets | Missing baseline | 1–4 baseline | Missing after | 1–4 after | At least 5 after |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| N5 | 100 | 28 | 53 | 9 | 72 | 19 |
| N4 | 300 | 167 | 121 | 149 | 137 | 14 |
| N3 | 650 | 358 | 254 | 342 | 269 | 39 |
| N2 | 1,000 | 689 | 280 | 666 | 300 | 34 |
| N1 | 2,062 | 1,720 | 328 | 1,691 | 355 | 16 |

The remaining gaps, including counts zero through four, are recorded in
[kanji-coverage.txt](kanji-coverage.txt). Regenerate that snapshot with
`python3 tools/audit_kanji_coverage.py --details > design/stories/kanji-coverage.txt`.
Counts use written practice bodies, exclude titles and hints, and include all
original Kotlin stories. Higher levels include targets introduced at lower levels.
An increase in the 1–4 column can mean a formerly missing kanji now appears.

This is a coverage expansion, not completion of the five-occurrence target.
The shortfalls are not reviewed exclusions: additional natural contexts are still
needed. We avoid turning a school holiday into an unrelated vocabulary list or
forcing technical vocabulary into elementary prose. In particular, the broad N1
inventory needs many more topics than a single conservation account. The report
retains every underused target rather than treating unaddressed kanji as covered.

The ten stories added across both batches preserve all 60 previously committed
authored stories and the 11 original stories, bringing Japanese practice to 81
texts (111 including Mandarin).

Validation on 23 November 2026: regenerated Kotlin from both JSON catalogues;
all 38 Android unit tests passed; debug APK, lint, and Android test APK builds
passed. The curated inventory validator and its four CLI tests passed. All 60
previously committed annotated stories were compared in full against commit
`30c0d3909a6359bc85de500da9eb6ca4a6dc8e70` and were identical. Device tests were
not run for this content batch. Standards review found no actionable violations;
spec review confirmed the audit and preservation checks and noted that the
five-use coverage goal remains incomplete. Issue #3 remains open.
