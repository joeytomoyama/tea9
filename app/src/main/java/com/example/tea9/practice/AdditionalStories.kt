package com.example.tea9.practice

/** Ordered, bundled originals. Each row is written form | reading | English meaning. */
internal fun story(id: String, title: String, english: String, rows: String,
    difficulty: Difficulty = when (id) {
        "after-the-rain", "old-letter", "library-window", "small-repair", "by-the-sea", "morning-market" -> Difficulty.N3
        else -> Difficulty.N2
    },
) = Story(
    id, title, english,
    rows.trimIndent().lineSequence().filter { it.isNotBlank() }.map {
        val parts = it.split('|')
        require(parts.size == 3) { "Invalid phrase in $id: $it" }
        StoryPhrase(parts[0], parts[1], parts[2])
    }.toList(), difficulty
)

internal val additionalStories = listOf(
    story("after-the-rain", "雨上がりの駅", "The station after the rain", """
        突然の|とつぜんの|sudden
        雨で、|あめで、|because of the rain,
        駅の|えきの|the station’s
        構内は|こうないは|interior
        混雑していた。|こんざつしていた。|was crowded.
        私は|わたしは|I
        改札の|かいさつの|the ticket gates
        近くで、|ちかくで、|nearby,
        重い|おもい|heavy
        荷物を|にもつを|luggage
        抱えた|かかえた|carrying
        女性に|じょせいに|a woman
        気づいた。|きづいた。|noticed.
        声をかけると、|こえをかけると、|when I spoke to her,
        彼女は|かのじょは|she
        少し|すこし|a little
        戸惑った|とまどった|hesitated
        後で|あとで|afterwards
        笑った。|わらった。|she smiled.
        一緒に|いっしょに|together
        階段を|かいだんを|the stairs
        上る|のぼる|climb
        うちに、|うちに、|while doing so,
        雨は|あめは|the rain
        次第に|しだいに|gradually
        弱まっていった。|よわまっていった。|grew lighter.
        特別な|とくべつな|special
        才能がなくても、|さいのうがなくても、|even without talent,
        誰かの|だれかの|someone’s
        負担を|ふたんを|burden
        減らすことは|へらすことは|to reduce it
        できる。|できる。|is possible.
        駅を|えきを|the station
        出ると、|でると、|upon leaving,
        濡れた|ぬれた|wet
        道に|みちに|on the road
        夕日が|ゆうひが|the evening sun
        映っていた。|うつっていた。|was reflected.
    """),
    story("old-letter", "古い手紙", "An old letter", """
        引っ越しの|ひっこしの|moving house
        準備を|じゅんびを|preparations
        していると、|していると、|while making them,
        引き出しの|ひきだしの|the drawer’s
        奥から|おくから|from the back
        古い|ふるい|old
        手紙が|てがみが|a letter
        出てきた。|でてきた。|turned up.
        祖母が|そぼが|my grandmother
        私の|わたしの|my
        進学を|しんがくを|further education
        祝って|いわって|to celebrate
        書いてくれた|かいてくれた|had written for me
        ものだった。|ものだった。|it was such a letter.
        当時は|とうじは|at the time
        何気なく|なにげなく|without much thought
        読んだ|よんだ|had read
        言葉が、|ことばが、|the words,
        今は|いまは|now
        深く|ふかく|deeply
        心に|こころに|in my heart
        響いた。|ひびいた。|resonated.
        急いで|いそいで|in a hurry
        結論を|けつろんを|a conclusion
        出す|だす|reach
        必要はない、と|ひつようはない、と|there is no need, she said,
        祖母は|そぼは|my grandmother
        書いていた。|かいていた。|had written.
        迷う|まよう|hesitate
        時間にも|じかんにも|even time spent
        意味があるのだ。|いみがあるのだ。|has meaning.
        私は|わたしは|I
        荷造りを|にづくりを|my packing
        中断して、|ちゅうだんして、|interrupted,
        久しぶりに|ひさしぶりに|for the first time in a while
        祖母へ|そぼへ|to my grandmother
        電話をかけた。|でんわをかけた。|made a phone call.
    """),
    story("shopping-street", "商店街の約束", "A promise on the shopping street", """
        商店街の|しょうてんがいの|on the shopping street
        本屋が|ほんやが|the bookshop
        閉店すると|へいてんすると|that it would close
        聞き、|きき、|hearing,
        私たちは|わたしたちは|we
        店主を|てんしゅを|the shop owner
        訪ねた。|たずねた。|visited.
        売り上げは|うりあげは|sales
        減っていたが、|へっていたが、|had fallen, but
        地域の|ちいきの|local
        人々との|ひとびととの|with the people
        つながりは|つながりは|the connections
        残っていた。|のこっていた。|remained.
        そこで、|そこで、|so,
        月に一度、|つきにいちど、|once a month,
        小さな|ちいさな|small
        読書会を|どくしょかいを|a reading group
        開くことを|ひらくことを|holding one
        提案した。|ていあんした。|we proposed.
        採算が|さいさんが|the finances
        合うかどうか、|あうかどうか、|whether it would pay off,
        すぐには|すぐには|immediately
        判断できなかった。|はんだんできなかった。|we could not judge.
        それでも|それでも|even so
        店主は|てんしゅは|the owner
        試してみようと|ためしてみようと|let us try it,
        言った。|いった。|said.
        最初の|さいしょの|the first
        会には、|かいには、|at the gathering,
        予想より|よそうより|more than expected
        多くの|おおくの|many
        人が|ひとが|people
        集まった。|あつまった。|came together.
    """),
    story("library-window", "図書館の窓", "The library window", """
        資格試験が|しかくしけんが|the qualification exam
        近づき、|ちかづき、|was approaching,
        私は|わたしは|I
        毎日|まいにち|every day
        図書館に|としょかんに|to the library
        通っていた。|かよっていた。|was going regularly.
        勉強時間を|べんきょうじかんを|my study time
        増やしても、|ふやしても、|even when I increased it,
        集中力は|しゅうちゅうりょくは|my concentration
        次第に|しだいに|gradually
        落ちていった。|おちていった。|declined.
        ある午後、|あるごご、|one afternoon,
        窓の外で|まどのそとで|outside the window
        揺れる|ゆれる|swaying
        木を|きを|the trees
        眺めながら、|ながめながら、|while watching,
        初めて|はじめて|for the first time
        長い|ながい|long
        休憩を|きゅうけいを|a break
        取った。|とった。|I took.
        戻ってから|もどってから|after returning
        問題を|もんだいを|the problems
        解くと、|とくと、|when I solved them,
        意外なほど|いがいなほど|surprisingly well
        頭が|あたまが|my mind
        働いた。|はたらいた。|worked.
        努力を|どりょくを|effort
        続けるには、|つづけるには、|to keep making,
        休む|やすむ|rest
        判断も|はんだんも|the decision too
        欠かせない。|かかせない。|is essential.
        私は|わたしは|I
        予定表に、|よていひょうに、|in my schedule,
        何もしない|なにもしない|do nothing
        時間を|じかんを|time
        書き加えた。|かきくわえた。|added.
    """),
    story("small-repair", "小さな修理", "A small repair", """
        父から|ちちから|from my father
        譲り受けた|ゆずりうけた|passed down to me
        時計が|とけいが|the watch
        動かなくなった。|うごかなくなった。|stopped working.
        新しい|あたらしい|new
        物を|ものを|a thing
        買う方が|かうほうが|buying it would be
        安いと|やすいと|cheaper,
        分かっていたが、|わかっていたが、|I knew, but
        私は|わたしは|I
        修理店へ|しゅうりてんへ|to a repair shop
        持っていった。|もっていった。|took it.
        店の|みせの|the shop’s
        主人は、|しゅじんは、|owner,
        内部の|ないぶの|internal
        仕組みを|しくみを|the mechanism
        丁寧に|ていねいに|carefully
        説明してくれた。|せつめいしてくれた。|explained to me.
        小さな|ちいさな|small
        部品を|ぶひんを|a part
        一つ|ひとつ|one
        交換すると、|こうかんすると、|after replacing,
        針は|はりは|the hands
        再び|ふたたび|again
        動き始めた。|うごきはじめた。|began to move.
        長く|ながく|for a long time
        使うことには、|つかうことには、|in using something,
        手間も|てまも|both effort
        費用も|ひようも|and expense
        かかる。|かかる。|takes.
        それでも、|それでも、|even so,
        失いたくない|うしないたくない|do not want to lose
        物には|ものには|for those things
        向き合う|むきあう|care for
        価値が|かちが|value
        あると思った。|あるとおもった。|I felt was real.
    """),
    story("by-the-sea", "海辺の決断", "A decision by the sea", """
        転職の|てんしょくの|about changing jobs
        返事を|へんじを|a reply
        する前に、|するまえに、|before giving it,
        私は|わたしは|I
        海辺を|うみべを|along the shore
        歩いた。|あるいた。|walked.
        新しい|あたらしい|new
        仕事には|しごとには|the job
        魅力があったが、|みりょくがあったが、|was appealing, but
        今の|いまの|current
        生活を|せいかつを|my life
        変えることが|かえることが|changing it
        不安だった。|ふあんだった。|made me anxious.
        波を|なみを|the waves
        見ていても、|みていても、|even watching,
        正解が|せいかいが|the right answer
        浮かぶわけでは|うかぶわけでは|would not simply appear
        なかった。|なかった。|before me.
        ただ、|ただ、|however,
        失敗を避ける|しっぱいをさける|avoiding failure
        ことばかり|ことばかり|only that
        考えていた|かんがえていた|had occupied my thoughts
        自分に|じぶんに|about myself
        気づいた。|きづいた。|I realized.
        大切なのは、|たいせつなのは、|what matters is
        選んだ|えらんだ|chose
        後で|あとで|afterwards
        責任を|せきにんを|responsibility
        持って|もって|taking
        取り組むことだ。|とりくむことだ。|and applying oneself.
        家に|いえに|home
        戻る|もどる|return
        頃には、|ころには、|by the time,
        自分の|じぶんの|my own
        言葉で|ことばで|in words
        返事ができた。|へんじができた。|I could give my answer.
    """),
    story("morning-market", "朝の市場", "The morning market", """
        出張先の|しゅっちょうさきの|where I was on a work trip
        町で、|まちで、|in the town,
        私は|わたしは|I
        朝の|あさの|morning
        市場を|いちばを|the market
        訪れた。|おとずれた。|visited.
        店先には、|みせさきには、|in front of the stalls,
        見慣れない|みなれない|unfamiliar
        野菜が|やさいが|vegetables
        並んでいた。|ならんでいた。|were lined up.
        旬の|しゅんの|seasonal
        食材について|しょくざいについて|about ingredients
        尋ねると、|たずねると、|when I asked,
        店の|みせの|the shop’s
        人は|ひとは|seller
        近くの|ちかくの|nearby
        畑の|はたけの|fields
        話を|はなしを|a story
        してくれた。|してくれた。|told me.
        普段は|ふだんは|usually
        値段しか|ねだんしか|only the price
        見ていなかったが、|みていなかったが、|I had looked at, but
        一つの|ひとつの|a single
        商品にも|しょうひんにも|even a product
        多くの|おおくの|many
        人の|ひとの|people’s
        工夫がある。|くふうがある。|ingenuity is present.
        私は|わたしは|I
        勧められた|すすめられた|the recommended
        野菜を|やさいを|vegetables
        買い、|かい、|bought,
        その夜、|そのよる、|that evening,
        簡単な|かんたんな|simple
        料理を|りょうりを|a dish
        作った。|つくった。|made.
        知らない|しらない|unfamiliar
        町が、|まちが、|the town,
        少し|すこし|a little
        身近に|みぢかに|more familiar
        感じられた。|かんじられた。|felt.
    """),
    story("forgotten-umbrella", "忘れ物の傘", "The forgotten umbrella", """
        電車を|でんしゃを|the train
        降りようとした|おりようとした|was about to get off
        とき、|とき、|when,
        隣の|となりの|next
        席に|せきに|on the seat
        傘が|かさが|an umbrella
        残っていた。|のこっていた。|had been left behind.
        持ち主らしい|もちぬしらしい|apparently the owner
        人は、|ひとは、|the person,
        すでに|すでに|already
        ホームを|ほーむを|along the platform
        歩いていた。|あるいていた。|was walking.
        私は|わたしは|I
        傘を|かさを|the umbrella
        手に取り、|てにとり、|picked up,
        扉が|とびらが|the doors
        閉まる|しまる|close
        前に|まえに|before
        声をかけた。|こえをかけた。|called out.
        彼は|かれは|he
        驚いた|おどろいた|surprised
        顔で|かおで|with an expression
        振り返り、|ふりかえり、|turned around,
        何度も|なんども|repeatedly
        礼を言った。|れいをいった。|thanked me.
        ほんの|ほんの|only
        数秒の|すうびょうの|a few seconds’
        出来事だったが、|できごとだったが、|event though it was,
        私の|わたしの|my
        気分まで|きぶんまで|even mood
        明るくなった。|あかるくなった。|brightened.
        些細な|ささいな|small
        行動でも、|こうどうでも、|even an action,
        一日の|いちにちの|a day’s
        印象を|いんしょうを|impression
        変えることが|かえることが|can change
        あるのだと|あるのだと|such a thing
        思った。|おもった。|I realized.
    """),
    story("mountain-light", "山道の灯り", "A light on the mountain path", """
        山を|やまを|the mountain
        登る|のぼる|climb
        途中で、|とちゅうで、|while on the way,
        急に|きゅうに|suddenly
        霧が|きりが|the fog
        濃くなった。|こくなった。|grew thick.
        頂上までは|ちょうじょうまでは|to the summit
        もう少しだったが、|もうすこしだったが、|it was not far, but
        足元さえ|あしもとさえ|even our footing
        見えにくく|みえにくく|hard to see
        なっていた。|なっていた。|had become.
        先へ|さきへ|further
        進みたい|すすみたい|want to go
        気持ちを|きもちを|that desire
        抑え、|おさえ、|holding back,
        私たちは|わたしたちは|we
        引き返すことに|ひきかえすことに|to turn back
        した。|した。|decided.
        途中の|とちゅうの|along the way
        小屋に|こやに|at a hut
        着くと、|つくと、|when we arrived,
        窓から|まどから|from the window
        温かい|あたたかい|warm
        灯りが|あかりが|a light
        漏れていた。|もれていた。|was spilling out.
        主人は|しゅじんは|the owner
        事情を|じじょうを|the circumstances
        聞き、|きき、|hearing,
        適切な|てきせつな|appropriate
        判断だったと|はんだんだったと|that it was a decision
        言ってくれた。|いってくれた。|told us.
        目標を|もくひょうを|one's goal
        諦めることと、|あきらめることと、|giving up on it and
        機会を|きかいを|an opportunity
        待つことは|まつことは|waiting for it
        同じではない。|おなじではない。|are not the same.
    """),
    story("place-to-belong", "新しい居場所", "A new place to belong", """
        知らない|しらない|unfamiliar
        町に|まちに|to a town
        移り住んだ|うつりすんだ|having moved
        ばかりの頃、|ばかりのころ、|when I had just done so,
        私は|わたしは|I
        休日を|きゅうじつを|my days off
        一人で|ひとりで|alone
        過ごしていた。|すごしていた。|was spending.
        ある日、|あるひ、|one day,
        近所の|きんじょの|in the neighborhood
        共同菜園で|きょうどうさいえんで|at a community garden
        手伝いを|てつだいを|helpers
        募集しているのを|ぼしゅうしているのを|being recruited
        見かけた。|みかけた。|I noticed.
        野菜の|やさいの|vegetables
        育て方は|そだてかたは|how to grow
        分からなかったが、|わからなかったが、|I did not know, but
        思い切って|おもいきって|taking the plunge
        参加した。|さんかした。|I joined in.
        世代の|せだいの|generations
        違う|ちがう|different
        人たちと|ひとたちと|with other people
        土を|つちを|soil
        運びながら、|はこびながら、|while carrying,
        自然に|しぜんに|naturally
        会話が|かいわが|conversation
        生まれた。|うまれた。|arose.
        居場所は、|いばしょは、|a place to belong
        最初から|さいしょから|from the start
        用意されているとは|よういされているとは|being ready-made
        限らない。|かぎらない。|is not guaranteed.
        少しずつ|すこしずつ|little by little
        関わることで、|かかわることで、|through getting involved,
        自分でも|じぶんでも|for oneself too
        作れるのだ。|つくれるのだ。|one can create it.
    """)
)
