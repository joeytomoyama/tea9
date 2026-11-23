package com.example.tea9.practice

/** Original Mandarin texts, grouped by estimated HSK 3.0 reading difficulty. */
internal val mandarinStories = listOf(
    story("zh-basic-hello", "你好", "Hello", """
        你好！|nǐ hǎo！|hello
        我|wǒ|I
        叫|jiào|am called
        小明。|xiǎo míng。|Xiaoming
        你|nǐ|you
        叫什么？|jiào shén me？|what is your name?
        我|wǒ|I
        是|shì|am
        学生。|xué shēng。|a student
        我|wǒ|I
        学|xué|study
        中文。|zhōng wén。|Chinese
        你|nǐ|you
        也|yě|also
        学中文吗？|xué zhōng wén ma？|do you study Chinese?
        我们|wǒ men|we
        一起|yī qǐ|together
        学吧。|xué ba。|let's study
        谢谢你！|xiè xie nǐ！|thank you
        再见！|zài jiàn！|goodbye
    """, difficulty = Difficulty.ZH_BASIC),
    story("zh-basic-water", "喝水", "A drink of water", """
        这是|zhè shì|this is
        水。|shuǐ。|water
        水|shuǐ|the water
        在|zài|is on
        桌上。|zhuō shàng。|the table
        我|wǒ|I
        喝水。|hē shuǐ。|drink water
        你|nǐ|you
        喝水吗？|hē shuǐ ma？|would you like water?
        妈妈|mā ma|Mum
        喝茶。|hē chá。|drinks tea
        爸爸|bà ba|Dad
        也|yě|also
        喝茶。|hē chá。|drinks tea
        这是|zhè shì|this is
        我的|wǒ de|my
        杯子。|bēi zi。|cup
        那是|nà shì|that is
        你的|nǐ de|your
        杯子。|bēi zi。|cup
        我们|wǒ men|we
        一起|yī qǐ|together
        喝水。|hē shuǐ。|drink water
    """, difficulty = Difficulty.ZH_BASIC),
    story("zh-basic-cat", "小猫", "The little cat", """
        看，|kàn，|look
        一只|yī zhī|one
        小猫！|xiǎo māo！|little cat
        小猫|xiǎo māo|the kitten
        在|zài|is
        这里。|zhè lǐ。|here
        它|tā|it
        很小。|hěn xiǎo。|is very small
        它|tā|it
        看我。|kàn wǒ。|looks at me
        我|wǒ|I
        也|yě|also
        看它。|kàn tā。|look at it
        小猫|xiǎo māo|the kitten
        走了。|zǒu le。|walks away
        它|tā|it
        去哪里？|qù nǎ lǐ？|where is it going?
        它|tā|it
        回家。|huí jiā。|goes home
        我|wǒ|I
        也|yě|also
        回家。|huí jiā。|go home
        小猫，|xiǎo māo，|little cat
        再见！|zài jiàn！|goodbye
    """, difficulty = Difficulty.ZH_BASIC),
    story("zh-new-neighbor", "新朋友", "A new friend", """
        今天|jīn tiān|today
        是|shì|is
        星期六。|xīng qī liù。|Saturday
        我|wǒ|I
        不去|bù qù|do not go to
        学校，|xué xiào，|school
        也|yě|also
        不去|bù qù|do not go to
        工作。|gōng zuò。|work
        早上|zǎo shàng|in the morning
        八点，|bā diǎn，|at eight
        我|wǒ|I
        和|hé|with
        妈妈|mā mā|my mother
        去|qù|go to
        买|mǎi|buy
        东西。|dōng xi。|things
        我们|wǒ men|we
        买了|mǎi le|bought
        苹果、|píng guǒ、|apples
        水|shuǐ|water
        和|hé|and
        面包。|miàn bāo。|bread
        回家|huí jiā|returning home
        的时候，|de shí hou，|when
        我们|wǒ men|we
        看见|kàn jiàn|see
        一个|yī gè|one
        小男孩。|xiǎo nán hái。|little boy
        他|tā|he
        和|hé|with
        爸爸|bà bà|his father
        在|zài|at
        我们家|wǒ men jiā|our home
        前面。|qián miàn。|in front
        妈妈|mā mā|my mother
        说：|shuō：|says
        “你们好！”|“nǐ men hǎo！”|hello
        男孩|nán hái|the boy
        说|shuō|says
        他|tā|he
        叫|jiào|is called
        小林，|xiǎo lín，|Xiaolin
        今年|jīn nián|this year
        七岁。|qī suì。|seven years old
        我|wǒ|I
        也是|yě shì|am also
        七岁。|qī suì。|seven years old
        他|tā|he
        喜欢|xǐ huān|likes
        看书，|kàn shū，|reading
        我|wǒ|I
        也|yě|also
        喜欢。|xǐ huān。|like it
        下午，|xià wǔ，|in the afternoon
        他|tā|he
        来|lái|comes to
        我家，|wǒ jiā，|my home
        我们|wǒ men|we
        一起|yī qǐ|together
        看|kàn|read
        一本|yī běn|one
        有|yǒu|with
        很多|hěn duō|many
        小动物的|xiǎo dòng wù de|little animals
        书。|shū。|book
        他|tā|he
        看|kàn|looks at
        小狗，|xiǎo gǒu，|the puppy
        我|wǒ|I
        看|kàn|look at
        小猫。|xiǎo māo。|the kitten
        我们|wǒ men|we
        都|dōu|both
        很|hěn|very
        高兴。|gāo xìng。|happy
    """, difficulty = Difficulty.HSK1),
    story("zh-lunch-box", "午饭在这里", "Lunch is here", """
        我爸爸|wǒ bà bà|my father
        每天|měi tiān|every day
        早上|zǎo shàng|in the morning
        很早|hěn zǎo|very early
        去|qù|goes to
        工作。|gōng zuò。|work
        今天|jīn tiān|today
        他|tā|he
        没有|méi yǒu|did not
        吃|chī|eat
        早饭。|zǎo fàn。|breakfast
        中午，|zhōng wǔ，|at noon
        妈妈|mā mā|my mother
        做了|zuò le|made
        米饭|mǐ fàn|rice
        和|hé|and
        鸡蛋。|jī dàn。|eggs
        她|tā|she
        把饭|bǎ fàn|the meal
        放在|fàng zài|places in
        一个|yī gè|a
        小盒子里，|xiǎo hé zi lǐ，|small box
        说：|shuō：|and says
        “我们|“wǒ men|we
        去|qù|go
        看|kàn|see
        爸爸吧。”|bà bà ba。”|Dad
        我|wǒ|I
        拿了|ná le|took
        一杯|yī bēi|a cup of
        水，|shuǐ，|water
        和|hé|with
        妈妈|mā mā|my mother
        一起|yī qǐ|together
        坐|zuò|ride
        公共汽车。|gōng gòng qì chē。|the bus
        车上|chē shàng|on the bus
        人|rén|people
        不多，|bù duō，|not many
        我们|wǒ men|we
        坐在|zuò zài|sit at
        窗边。|chuāng biān。|the window
        爸爸|bà bà|my father
        的|de|possessive
        学校|xué xiào|school
        不远，|bù yuǎn，|not far
        很快|hěn kuài|very soon
        就|jiù|then
        到了。|dào le。|we arrive
        他|tā|he
        看见|kàn jiàn|sees
        我们，|wǒ men，|us
        笑着|xiào zhe|smiling
        走过来。|zǒu guò lái。|walks over
        我们|wǒ men|we
        在|zài|in
        学校|xué xiào|the school
        后面|hòu miàn|behind
        吃|chī|eat
        午饭。|wǔ fàn。|lunch
        那里|nà lǐ|there
        有|yǒu|there is
        一棵|yī kē|one
        大树，|dà shù，|big tree
        也|yě|also
        有|yǒu|there is
        一张|yī zhāng|one
        小桌子。|xiǎo zhuō zi。|small table
        爸爸|bà bà|my father
        说：|shuō：|says
        “今天的|“jīn tiān de|today's
        午饭|wǔ fàn|lunch
        真好吃！”|zhēn hǎo chī！”|is really delicious
    """, difficulty = Difficulty.HSK1),
    story("zh-letter-home", "给姐姐的信", "A letter to my sister", """
        姐姐：|jiě jiě：|dear older sister
        你好！|nǐ hǎo！|hello
        你|nǐ|you
        在|zài|in
        北京|běi jīng|Beijing
        好吗？|hǎo ma？|are you well?
        我|wǒ|I
        和|hé|and
        爸爸妈妈|bà bà mā mā|Mum and Dad
        都|dōu|all
        很好。|hěn hǎo。|are well
        今天|jīn tiān|today
        这里|zhè lǐ|here
        下雨，|xià yǔ，|it is raining
        我们|wǒ men|we
        没有|méi yǒu|did not
        出去。|chū qù。|go out
        我|wǒ|I
        在|zài|at
        家里|jiā lǐ|home
        看书，|kàn shū，|read
        妈妈|mā mā|Mum
        做饭，|zuò fàn，|cooks
        爸爸|bà bà|Dad
        看|kàn|watches
        电视。|diàn shì。|television
        你的|nǐ de|your
        小猫|xiǎo māo|kitten
        在|zài|on
        椅子上|yǐ zi shàng|the chair
        睡觉。|shuì jiào。|is sleeping
        它|tā|it
        每天|měi tiān|every day
        吃|chī|eats
        很多|hěn duō|a lot of
        东西，|dōng xi，|food
        现在|xiàn zài|now
        很|hěn|very
        大了。|dà le。|big
        我的|wǒ de|my
        新老师|xīn lǎo shī|new teacher
        姓|xìng|has the surname
        王，|wáng，|Wang
        她|tā|she
        很好。|hěn hǎo。|is very nice
        我|wǒ|I
        每天|měi tiān|every day
        学|xué|learn
        几个|jǐ gè|a few
        汉字，|hàn zì，|Chinese characters
        也|yě|also
        学|xué|learn
        说|shuō|to speak
        汉语。|hàn yǔ。|Chinese
        你|nǐ|you
        什么时候|shén me shí hou|when
        回家？|huí jiā？|come home?
        我|wǒ|I
        想|xiǎng|want to
        和|hé|with
        你|nǐ|you
        一起|yī qǐ|together
        去|qù|go to
        公园，|gōng yuán，|the park
        也|yě|also
        想|xiǎng|want to
        听|tīng|hear
        你|nǐ|you
        说|shuō|talk about
        北京的|běi jīng de|Beijing's
        学校。|xué xiào。|school
        你|nǐ|you
        喜欢|xǐ huān|like
        那里的|nà lǐ de|there's
        饭吗？|fàn ma？|food?
        请|qǐng|please
        给我|gěi wǒ|to me
        写信。|xiě xìn。|write a letter
        弟弟|dì di|your younger brother
        小明。|xiǎo míng。|Xiaoming
    """, difficulty = Difficulty.HSK1),
    story("zh-weekend-library", "周末的图书馆", "A weekend at the library", """
        星期天|xīng qī tiān|on Sunday
        上午，|shàng wǔ，|morning
        我|wǒ|I
        第一次|dì yī cì|for the first time
        去了|qù le|went to
        家附近的|jiā fù jìn de|near my home
        图书馆。|tú shū guǎn。|the library
        以前|yǐ qián|before
        我|wǒ|I
        总觉得|zǒng jué de|always thought
        那里|nà lǐ|there
        只有|zhǐ yǒu|there were only
        学生|xué shēng|students
        才会去，|cái huì qù，|who would go
        所以|suǒ yǐ|so
        一直|yī zhí|all along
        没进去|méi jìn qù|had not gone inside
        看过。|kàn guò。|to look
        一进门，|yī jìn mén，|as soon as I entered
        我就|wǒ jiù|I immediately
        发现|fā xiàn|discovered
        自己|zì jǐ|myself
        想错了。|xiǎng cuò le。|had been wrong
        有的人|yǒu de rén|some people
        看报纸，|kàn bào zhǐ，|read newspapers
        有的人|yǒu de rén|some people
        用电脑，|yòng diàn nǎo，|use computers
        还有|hái yǒu|there are also
        父母|fù mǔ|parents
        带着|dài zhe|bringing
        孩子|hái zi|children
        读故事。|dú gù shi。|to read stories
        我|wǒ|I
        选了|xuǎn le|chose
        一本|yī běn|one
        介绍|jiè shào|introducing
        动物的|dòng wù de|animals
        书，|shū，|book
        坐在|zuò zài|sat beside
        窗边。|chuāng biān。|the window
        旁边的|páng biān de|nearby
        女孩|nǚ hái|girl
        问我|wèn wǒ|asked me
        这本书|zhè běn shū|this book
        好不好看。|hǎo bù hǎo kàn。|whether it was good
        我们|wǒ men|we
        聊了|liáo le|chatted
        几分钟，|jǐ fēn zhōng，|for a few minutes
        她|tā|she
        又|yòu|then
        给我|gěi wǒ|to me
        介绍了|jiè shào le|recommended
        另一本。|lìng yī běn。|another book
        回家前，|huí jiā qián，|before going home
        我|wǒ|I
        办了|bàn le|got
        借书卡。|jiè shū kǎ。|a library card
        原来|yuán lái|it turns out
        不用|bù yòng|without needing to
        买书，|mǎi shū，|buy books
        也能|yě néng|one can still
        读到|dú dào|read
        这么多|zhè me duō|so many
        有意思的|yǒu yì si de|interesting
        故事。|gù shi。|stories
        下周|xià zhōu|next week
        我|wǒ|I
        打算|dǎ suàn|plan to
        带|dài|bring
        弟弟|dì di|my younger brother
        一起来。|yī qǐ lái。|along
    """, difficulty = Difficulty.HSK2),
    story("zh-wind-clothes", "风把衣服吹干了", "How clothes dry", """
        洗好的|xǐ hǎo de|freshly washed
        衣服|yī fú|clothes
        为什么|wèi shén me|why
        会|huì|can
        慢慢|màn màn|slowly
        变干呢？|biàn gān ne？|become dry?
        我|wǒ|I
        小时候|xiǎo shí hou|when I was small
        以为|yǐ wéi|thought
        只有|zhǐ yǒu|only
        太阳|tài yáng|the sun
        才能|cái néng|could
        把衣服|bǎ yī fú|make clothes
        晒干。|shài gān。|dry
        后来|hòu lái|later
        发现，|fā xiàn，|I discovered
        有风的|yǒu fēng de|windy
        阴天，|yīn tiān，|cloudy days
        衣服|yī fú|clothes
        也会|yě huì|also can
        干。|gān。|dry
        衣服上的|yī fú shàng de|on the clothes
        水|shuǐ|water
        会|huì|will
        变成|biàn chéng|become
        我们|wǒ men|we
        看不见的|kàn bù jiàn de|cannot see
        水汽，|shuǐ qì，|water vapor
        进入|jìn rù|enter
        空气里。|kōng qì lǐ。|the air
        风|fēng|wind
        把|bǎ|takes
        附近的|fù jìn de|nearby
        水汽|shuǐ qì|water vapor
        带走，|dài zǒu，|away
        衣服|yī fú|clothes
        就|jiù|then
        更容易|gèng róng yì|more easily
        干。|gān。|dry
        如果|rú guǒ|if
        空气里|kōng qì lǐ|in the air
        已经|yǐ jīng|already
        有|yǒu|there is
        很多|hěn duō|a lot of
        水汽，|shuǐ qì，|water vapor
        衣服|yī fú|clothes
        通常|tōng cháng|usually
        就|jiù|then
        干得|gān de|dry
        比较慢。|bǐ jiào màn。|rather slowly
        所以|suǒ yǐ|so
        下雨的时候，|xià yǔ de shí hou，|when it rains
        我们|wǒ men|we
        常常|cháng cháng|often
        要等|yào děng|have to wait
        更久。|gèng jiǔ。|longer
        下次|xià cì|next time
        帮家里|bāng jiā lǐ|helping at home
        晾衣服，|liàng yī fú，|to hang clothes
        不妨|bù fáng|why not
        看看|kàn kàn|look at
        天气，|tiān qì，|the weather
        再|zài|then
        想想|xiǎng xiǎng|think about
        应该|yīng gāi|should
        挂在哪里。|guà zài nǎ lǐ。|where to hang them
    """, difficulty = Difficulty.HSK2),
    story("zh-bicycle-invitation", "一起骑车吧", "Let's go cycling", """
        小安：|xiǎo ān：|dear Xiao'an
        上次|shàng cì|last time
        你说|nǐ shuō|you said
        想|xiǎng|you wanted to
        多运动，|duō yùn dòng，|exercise more
        我也|wǒ yě|I also
        有|yǒu|have
        同样的|tóng yàng de|the same
        想法。|xiǎng fǎ。|idea
        这个|zhè ge|this
        星期六|xīng qī liù|Saturday
        下午|xià wǔ|afternoon
        有空吗？|yǒu kòng ma？|are you free?
        我们|wǒ men|we
        可以|kě yǐ|can
        去|qù|go to
        河边|hé biān|the riverside
        骑车。|qí chē。|to cycle
        那里|nà lǐ|there
        有|yǒu|there is
        一条|yī tiáo|one
        很长的|hěn cháng de|very long
        小路，|xiǎo lù，|path
        没有|méi yǒu|without
        汽车，|qì chē，|cars
        骑起来|qí qǐ lái|riding there
        很舒服。|hěn shū fu。|is pleasant
        我|wǒ|I
        去过|qù guò|have been there
        两次，|liǎng cì，|twice
        路上|lù shàng|along the way
        还有|hái yǒu|there is also
        一个|yī gè|one
        可以|kě yǐ|where one can
        喝茶的|hē chá de|drink tea
        地方。|dì fang。|place
        如果|rú guǒ|if
        你累了，|nǐ lèi le，|you get tired
        我们|wǒ men|we
        就|jiù|can then
        在那里|zài nà lǐ|there
        休息一下。|xiū xī yī xià。|rest a little
        不用|bù yòng|no need to
        骑得|qí de|ride
        太快，|tài kuài，|too fast
        也|yě|also
        不用|bù yòng|no need to
        走得|zǒu de|go
        太远。|tài yuǎn。|too far
        你|nǐ|you
        可以|kě yǐ|can
        骑|qí|ride
        哥哥的|gē gē de|your older brother's
        自行车，|zì xíng chē，|bicycle
        记得|jì de|remember to
        先|xiān|first
        问问|wèn wèn|ask
        他。|tā。|him
        要是|yào shì|if
        下雨，|xià yǔ，|it rains
        我们|wǒ men|we
        就|jiù|then
        改天|gǎi tiān|another day
        再去。|zài qù。|go instead
        请|qǐng|please
        星期五|xīng qī wǔ|on Friday
        以前|yǐ qián|before
        告诉我。|gào su wǒ。|let me know
    """, difficulty = Difficulty.HSK2),
    story("zh-missed-stop", "坐过站以后", "After missing my stop", """
        为了|wèi le|in order to
        准备|zhǔn bèi|prepare for
        下周的|xià zhōu de|next week's
        考试，|kǎo shì，|exam
        我|wǒ|I
        在|zài|on
        地铁上|dì tiě shàng|the subway
        看起了|kàn qǐ le|started reading
        复习资料。|fù xí zī liào。|revision notes
        等到|děng dào|by the time
        抬起头，|tái qǐ tóu，|I looked up
        才发现|cái fā xiàn|I realized
        已经|yǐ jīng|already
        坐过了|zuò guò le|had passed
        两站。|liǎng zhàn。|two stops
        我|wǒ|I
        赶紧|gǎn jǐn|hurriedly
        下车，|xià chē，|got off
        心里|xīn lǐ|in my heart
        有点|yǒu diǎn|a little
        着急。|zháo jí。|anxious
        本来|běn lái|originally
        想|xiǎng|I wanted to
        马上|mǎ shàng|immediately
        坐回去，|zuò huí qù，|ride back
        可是|kě shì|but
        站口的|zhàn kǒu de|at the station exit
        一张|yī zhāng|one
        海报|hǎi bào|poster
        吸引了|xī yǐn le|attracted
        我。|wǒ。|me
        附近的|fù jìn de|nearby
        文化馆|wén huà guǎn|cultural center
        正在|zhèng zài|was currently
        办|bàn|holding
        摄影展，|shè yǐng zhǎn，|a photography exhibition
        而且|ér qiě|and
        不要|bù yào|did not require
        门票。|mén piào。|an admission ticket
        我|wǒ|I
        想了想，|xiǎng le xiǎng，|thought a little
        决定|jué dìng|decided
        进去|jìn qù|to go in
        看一会儿。|kàn yī huìr。|for a while
        照片里|zhào piān lǐ|in the photographs
        有|yǒu|there were
        老街、|lǎo jiē、|old streets
        市场|shì chǎng|markets
        和|hé|and
        普通人的|pǔ tōng rén de|ordinary people's
        生活。|shēng huó。|lives
        其中|qí zhōng|among them
        一张|yī zhāng|one
        让我|ràng wǒ|made me
        想起了|xiǎng qǐ le|remember
        小时候|xiǎo shí hou|when I was small
        住过的|zhù guò de|I lived in
        地方。|dì fang。|a place
        我|wǒ|I
        给|gěi|to
        妈妈|mā mā|my mother
        发了|fā le|sent
        一条|yī tiáo|a
        消息，|xiāo xī，|message
        约她|yuē tā|inviting her
        周末|zhōu mò|on the weekend
        一起|yī qǐ|together
        来看。|lái kàn。|to come and see
        虽然|suī rán|although
        回家|huí jiā|getting home
        晚了，|wǎn le，|was later
        但|dàn|but
        这次|zhè cì|this
        坐错车|zuò cuò chē|wrong train ride
        也|yě|also
        带来了|dài lái le|brought
        一个|yī gè|a
        小惊喜。|xiǎo jīng xǐ。|small surprise
    """, difficulty = Difficulty.HSK3),
    story("zh-moon-letter", "同一轮月亮", "Under the same moon", """
        奶奶：|nǎi nǎi：|dear Grandma
        来这座|lái zhè zuò|coming to this
        城市|chéng shì|city
        已经|yǐ jīng|already
        一个月了。|yī gè yuè le。|it has been a month
        刚开始，|gāng kāi shǐ，|at the beginning
        我|wǒ|I
        连|lián|even
        买菜的|mǎi cài de|for grocery shopping
        地方|dì fang|places
        都|dōu|all
        找不到，|zhǎo bù dào，|could not find
        现在|xiàn zài|now
        已经|yǐ jīng|already
        能|néng|can
        给|gěi|for
        新同学|xīn tóng xué|new classmates
        介绍|jiè shào|recommend
        附近的|fù jìn de|nearby
        小店了。|xiǎo diàn le。|small shops
        你|nǐ|you
        不用|bù yòng|do not need to
        担心|dān xīn|worry about
        我，|wǒ，|me
        我|wǒ|I
        每天|měi tiān|every day
        都|dōu|always
        按时|àn shí|on time
        吃饭。|chī fàn。|eat
        昨天|zuó tiān|yesterday
        晚上，|wǎn shàng，|evening
        室友|shì yǒu|my roommate
        教我|jiāo wǒ|taught me
        做|zuò|to make
        你|nǐ|you
        常做的|cháng zuò de|often make
        那种|nà zhǒng|that kind of
        面条。|miàn tiáo。|noodles
        味道|wèi dào|the taste
        当然|dāng rán|of course
        和你的|hé nǐ de|compared with yours
        不一样，|bù yī yàng，|is different
        不过|bù guò|but
        已经|yǐ jīng|already
        很好吃了。|hěn hǎo chī le。|is quite delicious
        吃完以后，|chī wán yǐ hòu，|after eating
        我们|wǒ men|we
        去|qù|went to
        楼下|lóu xià|downstairs
        散步。|sàn bù。|for a walk
        我|wǒ|I
        看见|kàn jiàn|saw
        月亮，|yuè liàng，|the moon
        突然|tū rán|suddenly
        很想你。|hěn xiǎng nǐ。|missed you very much
        你|nǐ|you
        是不是|shì bù shì|perhaps
        也在|yě zài|were also
        窗边|chuāng biān|beside the window
        看月亮呢？|kàn yuè liàng ne？|looking at the moon?
        放假的时候，|fàng jià de shí hou，|during the holiday
        我|wǒ|I
        会|huì|will
        回家|huí jiā|come home
        住|zhù|stay
        几天，|jǐ tiān，|a few days
        到时候|dào shí hou|then
        请你|qǐng nǐ|please
        再教我|zài jiāo wǒ|teach me again
        一次|yī cì|once
        怎么|zěn me|how to
        做面条。|zuò miàn tiáo。|make noodles
        这次|zhè cì|this time
        我|wǒ|I
        一定|yī dìng|definitely
        认真|rèn zhēn|carefully
        记下来。|jì xià lái。|will write it down
    """, difficulty = Difficulty.HSK3),
    story("zh-city-trees", "树下为什么凉快", "Why it feels cooler under trees", """
        夏天|xià tiān|in summer
        走在|zǒu zài|walking on
        太阳下面，|tài yáng xià miàn，|under the sun
        和|hé|compared with
        站在|zhàn zài|standing
        树下，|shù xià，|under trees
        感觉|gǎn jué|the feeling
        往往|wǎng wǎng|often
        很不一样。|hěn bù yī yàng。|is quite different
        树叶|shù yè|tree leaves
        挡住了|dǎng zhù le|block
        一部分|yī bù fèn|part of
        阳光，|yáng guāng，|the sunlight
        所以|suǒ yǐ|so
        我们|wǒ men|we
        不用|bù yòng|do not have to
        直接|zhí jiē|directly
        晒太阳。|shài tài yáng。|be in the sun
        另外，|lìng wài，|in addition
        树木|shù mù|trees
        还会|hái huì|also can
        通过|tōng guò|through
        叶子|yè zi|their leaves
        向|xiàng|into
        空气中|kōng qì zhōng|the air
        释放|shì fàng|release
        水汽。|shuǐ qì。|water vapor
        这个|zhè ge|this
        过程|guò chéng|process
        也|yě|also
        会|huì|can
        带走|dài zǒu|carry away
        一些|yī xiē|some
        热量。|rè liàng。|heat
        不过，|bù guò，|however
        不是|bù shì|it is not
        所有的|suǒ yǒu de|all
        树|shù|trees
        效果|xiào guǒ|whose effect
        都一样。|dōu yī yàng。|is the same
        树的|shù de|the tree's
        大小、|dà xiǎo、|size
        叶子的|yè zi de|the leaves'
        多少，|duō shǎo，|quantity
        还有|hái yǒu|as well as
        周围的|zhōu wéi de|the surrounding
        环境，|huán jìng，|environment
        都会|dū huì|all can
        产生|chǎn shēng|have
        影响。|yǐng xiǎng。|an influence
        我们|wǒ men|we
        在|zài|in
        设计|shè jì|designing
        街道|jiē dào|streets
        和|hé|and
        广场时，|guǎng chǎng shí，|squares
        如果|rú guǒ|if
        多考虑|duō kǎo lǜ|we consider more
        这些|zhè xiē|these
        因素，|yīn sù，|factors
        就能|jiù néng|we can
        让|ràng|make
        步行的|bù xíng de|walking
        人们|rén men|people
        更舒服。|gèng shū fu。|more comfortable
        种一棵树|zhòng yī kē shù|planting a tree
        需要|xū yào|requires
        时间，|shí jiān，|time
        留下|liú xià|keeping
        一棵|yī kē|one
        大树|dà shù|big tree
        也|yě|also
        很重要。|hěn zhòng yào。|is important
    """, difficulty = Difficulty.HSK3),
    story("zh-umbrella-message", "伞上的纸条", "The note on the umbrella", """
        下班时|xià bān shí|when leaving work
        突然下起了雨，|tū rán xià qǐ le yǔ，|rain suddenly started
        我才想起|wǒ cái xiǎng qǐ|only then I remembered
        自己的伞|zì jǐ de sǎn|my umbrella
        留在了办公室。|liú zài le bàn gōng shì。|had been left in the office
        回去拿|huí qù ná|going back to get it
        至少要|zhì shǎo yào|would at least require
        二十分钟，|èr shí fēn zhōng，|twenty minutes
        于是|yú shì|so
        我决定|wǒ jué dìng|I decided
        先在门口等一等。|xiān zài mén kǒu děng yī děng。|to wait at the entrance
        旁边|páng biān|beside me
        有个年轻人|yǒu gè nián qīng rén|was a young man
        也没有带伞。|yě méi yǒu dài sǎn。|who also had no umbrella
        我们聊起|wǒ men liáo qǐ|we started talking about
        附近的交通，|fù jìn de jiāo tōng，|nearby transport
        才发现|cái fā xiàn|and discovered
        住在同一条街。|zhù zài tóng yī tiáo jiē。|we lived on the same street
        他提议|tā tí yì|he suggested
        一起坐车，|yī qǐ zuò chē，|taking a taxi together
        我却注意到|wǒ què zhù yì dào|but I noticed
        门边|mén biān|by the door
        放着一把旧伞。|fàng zhe yī bǎ jiù sǎn。|there was an old umbrella
        伞柄上|sǎn bǐng shàng|on its handle
        贴着纸条：|tiē zhe zhǐ tiáo：|a note was attached
        “需要的人|“xū yào de rén|whoever needs it
        可以借用，|kě yǐ jiè yòng，|may borrow it
        记得送回来。”|jì de sòng huí lái。”|remember to return it
        我们撑着伞|wǒ men chēng zhe sǎn|we opened the umbrella
        走到车站，|zǒu dào chē zhàn，|and walked to the stop
        一路上|yī lù shàng|along the way
        都在猜|dōu zài cāi|we kept guessing
        是谁留下的。|shì shuí liú xià de。|who had left it
        第二天|dì èr tiān|the next day
        我送伞回来时，|wǒ sòng sǎn huí lái shí，|when I brought it back
        带了一张|dài le yī zhāng|I brought a
        新的纸条，|xīn de zhǐ tiáo，|new note
        写着|xiě zhe|which said
        简单的|jiǎn dān de|a simple
        “谢谢”。|“xiè xiè”。|thank you
        我不知道|wǒ bù zhī dao|I did not know
        对方|duì fāng|whether the other person
        会不会看到，|huì bù huì kàn dào，|would see it
        但还是想|dàn hái shì xiǎng|but still wanted
        让这份好意|ràng zhè fèn hǎo yì|this kindness
        得到一个回应。|dé dào yī gè huí yìng。|to receive an answer
    """, difficulty = Difficulty.HSK4),
    story("zh-cold-window", "窗户上的小水珠", "Drops on the window", """
        冬天|dōng tiān|in winter
        坐长途汽车，|zuò cháng tú qì chē，|riding a long-distance bus
        窗户内侧|chuāng hù nèi cè|the inside of the window
        有时会出现|yǒu shí huì chū xiàn|sometimes develops
        一层小水珠。|yī céng xiǎo shuǐ zhū。|a layer of little drops
        小时候|xiǎo shí hou|when I was small
        我总以为|wǒ zǒng yǐ wéi|I always thought
        是外面的雨|shì wài miàn de yǔ|it was rain outside
        漏了进来。|lòu le jìn lái。|leaking in
        后来才知道，|hòu lái cái zhī dao，|only later did I learn
        车里温暖的空气|chē lǐ wēn nuǎn de kōng qì|the warm air inside
        含有水汽，|hán yǒu shuǐ qì，|contains water vapor
        遇到冷玻璃时，|yù dào lěng bō lí shí，|which upon meeting cold glass
        就可能凝结|jiù kě néng níng jié|can condense
        成小水珠。|chéng xiǎo shuǐ zhū。|into little water drops
        所以|suǒ yǐ|therefore
        即使|jí shǐ|even if
        外面没有下雨，|wài miàn méi yǒu xià yǔ，|it is not raining outside
        窗上|chuāng shàng|on the window
        也可能变湿。|yě kě néng biàn shī。|it can still become wet
        车里的人|chē lǐ de rén|the people inside
        越多，|yuè duō，|the more there are
        呼吸带来的|hū xī dài lái de|brought by breathing
        水汽|shuǐ qì|the water vapor
        也越多。|yě yuè duō。|also increases
        这种现象|zhè zhǒng xiàn xiàng|this phenomenon
        和夏天|hé xià tiān|and in summer
        冷饮杯外面的|lěng yǐn bēi wài miàn de|outside a cold drink glass
        水珠|shuǐ zhū|the droplets
        有相似之处。|yǒu xiāng sì zhī chù。|have similarities
        不过|bù guò|however
        一个发生在|yī gè fā shēng zài|one happens on
        玻璃内侧，|bō lí nèi cè，|the inside of glass
        一个发生在|yī gè fā shēng zài|the other happens on
        杯子外侧。|bēi zi wài cè。|the outside of a cup
        生活中|shēng huó zhōng|in daily life
        许多看起来|xǔ duō kàn qǐ lái|many seemingly
        不相关的事情，|bù xiāng guān de shì qing，|unrelated things
        背后|bèi hòu|behind them
        可能有|kě néng yǒu|may have
        同样的道理。|tóng yàng de dào lǐ。|the same principle
        多问一句|duō wèn yī jù|asking one more
        “为什么”，|“wèi shén me”，|why
        普通的旅程|pǔ tōng de lǚ chéng|an ordinary trip
        也能变成|yě néng biàn chéng|can also become
        一次观察。|yī cì guān chá。|an observation
    """, difficulty = Difficulty.HSK4),
    story("zh-moving-letter", "搬家以后", "After moving house", """
        小雨：|xiǎo yǔ：|dear Xiaoyu
        新家的生活|xīn jiā de shēng huó|life in my new home
        比我想象的|bǐ wǒ xiǎng xiàng de|than I imagined
        忙得多。|máng de duō。|is much busier
        搬来以后，|bān lái yǐ hòu，|after moving in
        我花了好几天|wǒ huā le hǎo jǐ tiān|I spent several days
        整理东西，|zhěng lǐ dōng xi，|organizing things
        却一直|què yī zhí|but still
        没有找到|méi yǒu zhǎo dào|have not found
        那只蓝色的杯子。|nà zhǐ lán sè de bēi zi。|that blue cup
        你说过|nǐ shuō guò|you once said
        东西越少|dōng xi yuè shǎo|the fewer things there are
        越容易搬家，|yuè róng yì bān jiā，|the easier moving is
        现在我终于|xiàn zài wǒ zhōng yú|now I finally
        明白了。|míng bai le。|understand
        不过|bù guò|however
        这里也有|zhè lǐ yě yǒu|here there are also
        让我惊喜的地方。|ràng wǒ jīng xǐ de dì fang。|things that surprise me pleasantly
        每天早上|měi tiān zǎo shàng|every morning
        走路十分钟|zǒu lù shí fēn zhōng|walking for ten minutes
        就能到河边，|jiù néng dào hé biān，|gets me to the riverside
        晚上|wǎn shàng|in the evening
        还能看到|hái néng kàn dào|one can also see
        对岸的灯。|duì àn de dēng。|the lights on the opposite bank
        邻居阿姨|lín jū ā yí|the neighbor auntie
        送来了|sòng lái le|brought over
        自己种的青菜，|zì jǐ zhòng de qīng cài，|vegetables she grew
        说|shuō|saying
        一个人住|yī gè rén zhù|living alone
        也要好好吃饭。|yě yào hǎo hǎo chī fàn。|one must still eat properly
        昨天|zuó tiān|yesterday
        我终于|wǒ zhōng yú|I finally
        把厨房|bǎ chú fáng|the kitchen
        收拾好了，|shōu shi hǎo le，|got organized
        第一次|dì yī cì|and for the first time
        在新家|zài xīn jiā|in my new home
        做了晚饭。|zuò le wǎn fàn。|made dinner
        等你有空|děng nǐ yǒu kòng|when you have time
        来玩的时候，|lái wán de shí hou，|to come and visit
        我们可以|wǒ men kě yǐ|we can
        一起去买菜，|yī qǐ qù mǎi cài，|go grocery shopping together
        再试着|zài shì zhe|then try to
        做你上次|zuò nǐ shàng cì|make what you last time
        教我的那道菜。|jiāo wǒ de nà dào cài。|taught me to cook
        杯子找不到|bēi zi zhǎo bù dào|not finding the cup
        也没关系，|yě méi guān xì，|does not matter
        我会给你|wǒ huì gěi nǐ|I will prepare for you
        准备新的。|zhǔn bèi xīn de。|a new one
    """, difficulty = Difficulty.HSK4),
    story("zh-lending-tools", "借来的电钻", "The borrowed drill", """
        家里的书架|jiā lǐ de shū jià|the bookshelf at home
        松动了，|sōng dòng le，|had become loose
        我打算|wǒ dǎ suàn|I planned to
        买一把电钻|mǎi yī bǎ diàn zuàn|buy an electric drill
        自己修理。|zì jǐ xiū lǐ。|and fix it myself
        下单之前，|xià dān zhī qián，|before ordering
        邻居问我|lín jū wèn wǒ|a neighbor asked me
        一年能用几次。|yī nián néng yòng jǐ cì。|how many times a year I would use it
        这个问题|zhè ge wèn tí|this question
        让我犹豫了。|ràng wǒ yóu yù le。|made me hesitate
        他带我|tā dài wǒ|he took me
        到社区中心，|dào shè qū zhōng xīn，|to the community center
        那里竟然|nà lǐ jìng rán|where unexpectedly
        可以借到|kě yǐ jiè dào|one could borrow
        各种工具。|gè zhǒng gōng jù。|all kinds of tools
        工作人员|gōng zuò rén yuán|the staff member
        不仅登记了|bù jǐn dēng jì le|not only registered
        我的联系方式，|wǒ de lián xì fāng shì，|my contact information
        还提醒我|hái tí xǐng wǒ|but also reminded me
        先阅读|xiān yuè dú|to first read
        使用说明。|shǐ yòng shuō míng。|the instructions
        归还之前|guī huán zhī qián|before returning it
        要检查|yào jiǎn chá|one should check
        有没有损坏。|yǒu méi yǒu sǔn huài。|whether it was damaged
        修好书架后，|xiū hǎo shū jià hòu，|after fixing the bookshelf
        我把工具|wǒ bǎ gōng jù|I took the tool
        擦干净，|cā gān jìng，|and cleaned it
        按时送了回去。|àn shí sòng le huí qù。|then returned it on time
        后来|hòu lái|later
        我又参加了|wǒ yòu cān jiā le|I also joined
        中心的讨论会，|zhōng xīn de tǎo lùn huì，|a discussion at the center
        才知道|cái zhī dao|and only then learned
        维护这些工具|wéi hù zhè xiē gōng jù|maintaining these tools
        并不是|bìng bù shì|was not
        没有成本的。|méi yǒu chéng běn de。|without costs
        借用方便了|jiè yòng fāng biàn le|borrowing made things easier
        大家的生活，|dà jiā de shēng huó，|for everyone's lives
        也需要|yě xū yào|but also requires
        明确的规则|míng què de guī zé|clear rules
        和共同的责任。|hé gòng tóng de zé rèn。|and shared responsibility
        我原本|wǒ yuán běn|originally I
        只想解决|zhǐ xiǎng jiě jué|only wanted to solve
        一个小问题，|yī gè xiǎo wèn tí，|one small problem
        最后却开始|zuì hòu què kāi shǐ|but finally started
        重新考虑|chóng xīn kǎo lǜ|to reconsider
        自己和邻居|zì jǐ hé lín jū|myself and my neighbors
        可以怎样|kě yǐ zěn yàng|how we could
        分享资源。|fēn xiǎng zī yuán。|share resources
    """, difficulty = Difficulty.HSK5),
    story("zh-bread-waiting", "面团里的时间", "Time inside the dough", """
        第一次学做面包，|dì yī cì xué zuò miàn bāo，|when I first learned to bake bread
        我最不习惯的|wǒ zuì bù xí guàn de|what I found hardest to get used to
        不是揉面，|bù shì róu miàn，|was not kneading
        而是等待。|ér shì děng dài。|but waiting
        面团放在那里，|miàn tuán fàng zài nà lǐ，|the dough just sat there
        似乎|sì hū|seemingly
        什么都没发生。|shén me dōu méi fā shēng。|nothing was happening
        老师却说，|lǎo shī què shuō，|but the teacher said
        酵母正在|jiào mǔ zhèng zài|the yeast was
        利用糖分，|lì yòng táng fēn，|using sugars
        产生的气体|chǎn shēng de qì tǐ|and the gas produced
        会使面团|huì shǐ miàn tuán|would make the dough
        慢慢膨胀。|màn màn péng zhàng。|slowly expand
        房间的温度|fáng jiān de wēn dù|the room's temperature
        不同，|bù tóng，|being different
        等待的时间|děng dài de shí jiān|the waiting time
        也会不同。|yě huì bù tóng。|would also vary
        因此|yīn cǐ|therefore
        不能只盯着|bù néng zhǐ dīng zhe|one cannot just stare at
        食谱上的数字，|shí pǔ shàng de shù zì，|the numbers in a recipe
        还要观察|hái yào guān chá|but must also observe
        面团本身的状态。|miàn tuán běn shēn de zhuàng tài。|the dough's own condition
        我急着|wǒ jí zhe|I was eager to
        把第一批|bǎ dì yī pī|put the first batch
        放进烤箱，|fàng jìn kǎo xiāng，|in the oven
        结果|jié guǒ|as a result
        面包不够松软。|miàn bāo bù gòu sōng ruǎn。|the bread was not fluffy enough
        第二次|dì èr cì|the second time
        我放慢速度，|wǒ fàng màn sù dù，|I slowed down
        把等待|bǎ děng dài|and treated waiting
        也当作|yě dàng zuò|also as
        制作的一部分。|zhì zuò de yī bù fèn。|part of the process
        最后|zuì hòu|in the end
        端出来的面包|duān chū lái de miàn bāo|the bread that came out
        虽然|suī rán|although
        形状不整齐，|xíng zhuàng bù zhěng qí，|its shape was uneven
        口感却好了很多。|kǒu gǎn què hǎo le hěn duō。|its texture was much better
        有些变化|yǒu xiē biàn huà|some changes
        看不见，|kàn bù jiàn，|cannot be seen
        并不意味着|bìng bù yì wèi zhe|which does not mean
        它们没有发生。|tā men méi yǒu fā shēng。|they are not happening
        那天以后，|nà tiān yǐ hòu，|since that day
        我再遇到|wǒ zài yù dào|when I encounter again
        需要时间的事情，|xū yào shí jiān de shì qing，|things that need time
        会先想起|huì xiān xiǎng qǐ|I first remember
        厨房里的|chú fáng lǐ de|in the kitchen
        那盆面团。|nà pén miàn tuán。|that bowl of dough
    """, difficulty = Difficulty.HSK5),
    story("zh-letter-to-teacher", "给老师的近况", "News for my teacher", """
        老师您好：|lǎo shī nín hǎo：|dear teacher
        毕业多年，|bì yè duō nián，|many years after graduation
        我最近|wǒ zuì jìn|I recently
        才真正体会到|cái zhēn zhèng tǐ huì dào|only truly came to understand
        您说过的|nín shuō guò de|what you once said
        一句话：|yī jù huà：|one sentence
        不要急着|bù yào jí zhe|do not rush to
        替别人|tì bié rén|for other people
        完成思考。|wán chéng sī kǎo。|finish the thinking
        今年|jīn nián|this year
        我开始负责|wǒ kāi shǐ fù zé|I started being responsible for
        培训新同事。|péi xùn xīn tóng shì。|training new colleagues
        起初|qǐ chū|at first
        只要有人提问，|zhǐ yào yǒu rén tí wèn，|whenever someone asked a question
        我就马上|wǒ jiù mǎ shàng|I immediately
        给出答案，|gěi chū dá àn，|gave an answer
        觉得这样|jué de zhè yàng|thinking this way
        最有效率。|zuì yǒu xiào lǜ。|was most efficient
        可是|kě shì|however
        同样的问题|tóng yàng de wèn tí|the same questions
        不断出现，|bù duàn chū xiàn，|kept coming up
        大家|dà jiā|everyone
        也越来越|yě yuè lái yuè|also increasingly
        依赖我。|yī lài wǒ。|depended on me
        后来|hòu lái|later
        我试着|wǒ shì zhe|I tried to
        先问问他们|xiān wèn wèn tā men|first ask them
        已经尝试过什么，|yǐ jīng cháng shì guò shén me，|what they had already tried
        再一起|zài yī qǐ|then together
        讨论下一步。|tǎo lùn xià yī bù。|discuss the next step
        一开始|yī kāi shǐ|at the start
        花的时间|huā de shí jiān|the time spent
        反而更多，|fǎn ér gèng duō，|was greater instead
        但慢慢地，|dàn màn màn de，|but gradually
        他们能独立|tā men néng dú lì|they could independently
        解决问题了。|jiě jué wèn tí le。|solve problems
        我终于明白，|wǒ zhōng yú míng bai，|I finally understood
        耐心|nài xīn|patience
        并不是|bìng bù shì|is not
        单纯地等待，|dān chún de děng dài，|simply waiting
        而是愿意|ér shì yuàn yì|but being willing
        给另一个人|gěi lìng yī gè rén|to give another person
        成长的空间。|chéng zhǎng de kōng jiān。|room to grow
        以前|yǐ qián|in the past
        只顾着|zhǐ gù zhe|I only focused on
        记住知识，|jì zhù zhī shi，|remembering knowledge
        现在|xiàn zài|now
        才开始理解|cái kāi shǐ lǐ jiě|I am only starting to understand
        您当年的用心。|nín dāng nián de yòng xīn。|your care back then
        希望|xī wàng|I hope
        有机会|yǒu jī huì|to have a chance
        当面|dāng miàn|in person
        向您道谢。|xiàng nín dào xiè。|to thank you
    """, difficulty = Difficulty.HSK5),
    story("zh-night-light", "给夜晚留一点暗", "Leaving some darkness at night", """
        街道改造的|jiē dào gǎi zào de|the street renovation's
        意见征集会上，|yì jiàn zhēng jí huì shàng，|public consultation meeting
        大多数人|dà duō shù rén|most people
        主张|zhǔ zhāng|advocated
        增加照明。|zēng jiā zhào míng。|adding lighting
        理由很充分：|lǐ yóu hěn chōng fèn：|the reasons were sound
        夜里看得清，|yè lǐ kàn de qīng，|seeing clearly at night
        走路才安心。|zǒu lù cái ān xīn。|makes walking feel safe
        然而|rán ér|however
        住在路边的居民|zhù zài lù biān de jū mín|residents living along the road
        也提出了|yě tí chū le|also raised
        自己的困扰，|zì jǐ de kùn rǎo，|their own concern
        有些灯光|yǒu xiē dēng guāng|some lights
        直接照进卧室，|zhí jiē zhào jìn wò shì，|shine straight into bedrooms
        拉上窗帘|lā shàng chuāng lián|closing the curtains
        也无法完全遮住。|yě wú fǎ wán quán zhē zhù。|cannot fully block them
        讨论一度|tǎo lùn yī dù|the discussion for a time
        变成了|biàn chéng le|became
        支持明亮|zhī chí míng liàng|supporting brightness
        还是支持黑暗的|hái shì zhī chí hēi àn de|or supporting darkness
        选择题。|xuǎn zé tí。|a multiple-choice question
        一位工程师|yī wèi gōng chéng shī|an engineer
        建议|jiàn yì|suggested
        换一种问法：|huàn yī zhǒng wèn fǎ：|asking differently
        哪些地方|nǎ xiē dì fang|which places
        需要照亮，|xū yào zhào liàng，|need illumination
        光应该|guāng yīng gāi|where should the light
        投向哪里，|tóu xiàng nǎ lǐ，|be directed
        又应该|yòu yīng gāi|and should
        在什么时间|zài shén me shí jiān|at what times
        降低亮度？|jiàng dī liàng dù？|brightness be reduced?
        问题具体以后，|wèn tí jù tǐ yǐ hòu，|once the questions were specific
        大家发现|dà jiā fā xiàn|everyone found
        并非|bìng fēi|it was not that
        所有要求|suǒ yǒu yāo qiú|all requests
        都互相冲突。|dōu hù xiāng chōng tū。|conflicted with one another
        新方案|xīn fāng àn|the new plan
        调整了|tiáo zhěng le|adjusted
        灯具的方向，|dēng jù de fāng xiàng，|the lamps' direction
        也安排了|yě ān pái le|and arranged
        分时控制。|fēn shí kòng zhì。|time-based controls
        这件事|zhè jiàn shì|this matter
        让我意识到，|ràng wǒ yì shí dào，|made me realize
        公共讨论的价值|gōng gòng tǎo lùn de jià zhí|the value of public discussion
        不只在于|bù zhǐ zài yú|lies not only in
        争取最多的赞同，|zhēng qǔ zuì duō de zàn tóng，|seeking the most approval
        还在于|hái zài yú|but also in
        把看似对立的需求|bǎ kàn shì duì lì de xū qiú|taking seemingly opposing needs
        拆开来看，|chāi kāi lái kàn，|and examining them separately
        寻找|xún zhǎo|looking for
        能够同时|néng gòu tóng shí|what can at the same time
        改善不同生活的|gǎi shàn bù tóng shēng huó de|improve different lives
        办法。|bàn fǎ。|a solution
    """, difficulty = Difficulty.HSK6),
    story("zh-sound-map", "一张听得见的地图", "A map you can hear", """
        整理社区资料时，|zhěng lǐ shè qū zī liào shí，|while organizing community materials
        我们发现|wǒ men fā xiàn|we discovered
        照片不少，|zhào piān bù shǎo，|there were many photographs
        声音的记录|shēng yīn de jì lù|but records of sound
        却几乎没有。|què jī hū méi yǒu。|were almost absent
        于是|yú shì|so
        几位居民|jǐ wèi jū mín|several residents
        决定|jué dìng|decided to
        制作一张|zhì zuò yī zhāng|make a
        声音地图。|shēng yīn dì tú。|sound map
        有人录下|yǒu rén lù xià|someone recorded
        清晨的市场，|qīng chén de shì chǎng，|the early-morning market
        有人记录|yǒu rén jì lù|someone captured
        旧钟报时，|jiù zhōng bào shí，|an old clock striking
        还有人|hái yǒu rén|and someone else
        专门收集|zhuān mén shōu jí|specifically collected
        不同屋顶上|bù tóng wū dǐng shàng|on different roofs
        落雨的声音。|luò yǔ de shēng yīn。|the sound of falling rain
        刚开始，|gāng kāi shǐ，|at first
        我们只追求|wǒ men zhǐ zhuī qiú|we pursued only
        录音清楚，|lù yīn qīng chu，|clear recordings
        后来|hòu lái|later
        却遇到了|què yù dào le|we encountered
        一个难题：|yī gè nán tí：|a difficulty
        环境声里|huán jìng shēng lǐ|in ambient sound
        常常夹着|cháng cháng jiā zhe|there are often mixed in
        人们的谈话。|rén men de tán huà。|people's conversations
        即使|jí shǐ|even if
        录制发生在|lù zhì fā shēng zài|recording takes place in
        公共场所，|gōng gòng chǎng suǒ，|a public place
        也不能|yě bù néng|one cannot simply
        想当然地|xiǎng dāng rán de|take it for granted
        把所有内容|bǎ suǒ yǒu nèi róng|that all the content
        随意公开。|suí yì gōng kāi。|may be published freely
        团队开始|tuán duì kāi shǐ|the team began
        逐段检查，|zhú duàn jiǎn chá，|checking each section
        涉及个人的部分|shè jí gè rén de bù fèn|parts involving individuals
        先征求意见，|xiān zhēng qiú yì jiàn，|first seeking their views
        无法确认的|wú fǎ què rèn de|what could not be confirmed
        就不放上地图。|jiù bù fàng shàng dì tú。|was not put on the map
        最后的作品|zuì hòu de zuò pǐn|the final work
        没有我们想象中|méi yǒu wǒ men xiǎng xiàng zhōng|was not as we imagined
        那么热闹，|nà me rè nao，|so bustling
        却让|què ràng|but made
        每个人|měi gè rén|everyone
        更认真地|gèng rèn zhēn de|more carefully
        思考|sī kǎo|consider
        记录的目的。|jì lù de mù dì。|the purpose of recording
        保存记忆|bǎo cún jì yì|preserving memory
        很重要，|hěn zhòng yào，|is important
        尊重|zūn zhòng|but respecting
        被记录的人|bèi jì lù de rén|the people recorded
        同样重要。|tóng yàng zhòng yào。|is equally important
    """, difficulty = Difficulty.HSK6),
    story("zh-old-train-letter", "没有寄出的旅行信", "The unsent travel letter", """
        亲爱的朋友：|qīn ài de péng you：|dear friend
        这封信|zhè fēng xìn|this letter
        原本应该|yuán běn yīng gāi|should originally
        在旅途中|zài lǚ tú zhōng|during my journey
        寄给你，|jì gěi nǐ，|have been sent to you
        却一直|què yī zhí|but it has kept
        留在背包里。|liú zài bēi bāo lǐ。|staying in my backpack
        我经过|wǒ jīng guò|I passed through
        几座城市，|jǐ zuò chéng shì，|several cities
        拍了许多照片，|pāi le xǔ duō zhào piān，|and took many photos
        每次提笔|měi cì tí bǐ|but every time I started writing
        都觉得|dōu jué de|I felt
        那些地名|nà xiē dì míng|those place names
        不足以说明|bù zú yǐ shuō míng|were not enough to explain
        我经历了什么。|wǒ jīng lì le shén me。|what I had experienced
        真正记得的，|zhēn zhèng jì de de，|what I truly remember
        往往|wǎng wǎng|often
        是地图上|shì dì tú shàng|are on the map
        找不到的细节：|zhǎo bù dào de xì jié：|details that cannot be found
        等车时|děng chē shí|while waiting for a train
        递来的热水，|dì lái de rè shuǐ，|hot water offered to me
        店主|diàn zhǔ|a shopkeeper
        反复解释|fǎn fù jiě shì|patiently explaining again and again
        的一道菜，|de yī dào cài，|a dish
        以及|yǐ jí|as well as
        一个孩子|yī gè hái zi|a child
        替我|tì wǒ|on my behalf
        指错了路|zhǐ cuò le lù|giving the wrong direction
        之后|zhī hòu|afterwards
        认真的道歉。|rèn zhēn de dào qiàn。|earnestly apologizing
        过去|guò qù|in the past
        我总把旅行|wǒ zǒng bǎ lǚ xíng|I always treated travel
        看成|kàn chéng|as
        离开熟悉生活的|lí kāi shú xī shēng huó de|leaving familiar life
        机会，|jī huì，|an opportunity
        这次|zhè cì|this time
        却不断发现|què bù duàn fā xiàn|I kept discovering
        陌生的地方|mò shēng de dì fang|unfamiliar places
        也藏着|yě cáng zhe|also hide
        熟悉的关心。|shú xī de guān xīn。|familiar care
        现在|xiàn zài|now
        我已经回家，|wǒ yǐ jīng huí jiā，|I have already come home
        才终于|cái zhōng yú|and only at last
        知道该怎样|zhī dao gāi zěn yàng|know how to
        写完这封信。|xiě wán zhè fēng xìn。|finish this letter
        下次见面，|xià cì jiàn miàn，|next time we meet
        我想先|wǒ xiǎng xiān|I would like first
        请你喝杯茶，|qǐng nǐ hē bēi chá，|to invite you for tea
        不急着|bù jí zhe|without rushing to
        打开相册，|dǎ kāi xiàng cè，|open the photo album
        只把|zhǐ bǎ|and simply take
        那些小事|nà xiē xiǎo shì|those small things
        慢慢讲给你听。|màn màn jiǎng gěi nǐ tīng。|and slowly tell them to you
    """, difficulty = Difficulty.HSK6),
    story("zh-reading-room", "留下空位的阅览室", "The seat left empty", """
        社区阅览室|shè qū yuè lǎn shì|the community reading room
        准备更新|zhǔn bèi gēng xīn|was preparing to update
        预约系统，|yù yuē xì tǒng，|its reservation system
        负责人|fù zé rén|the coordinator
        提出|tí chū|proposed
        将所有座位|jiāng suǒ yǒu zuò wèi|putting every seat
        纳入线上管理，|nà rù xiàn shàng guǎn lǐ，|under online management
        以免|yǐ miǎn|to avoid
        有人白跑一趟。|yǒu rén bái pǎo yī tàng。|people coming for nothing
        从使用效率看，|cóng shǐ yòng xiào lǜ kàn，|from an efficiency perspective
        这个方案|zhè ge fāng àn|the proposal
        几乎无可挑剔。|jī hū wú kě tiāo tī。|was almost faultless
        然而|rán ér|however
        一位志愿者|yī wèi zhì yuàn zhě|a volunteer
        提醒大家，|tí xǐng dà jiā，|reminded everyone
        常来阅报的老人|cháng lái yuè bào de lǎo rén|the older newspaper readers who often came
        并不都|bìng bù dōu|were not all
        习惯使用手机。|xí guàn shǐ yòng shǒu jī。|used to using smartphones
        如果|rú guǒ|if
        唯一的入口|wéi yī de rù kǒu|the sole point of entry
        变成|biàn chéng|became
        一个屏幕，|yī gè píng mù，|a screen
        原本开放的空间|yuán běn kāi fàng de kōng jiān|the originally open space
        反而可能|fǎn ér kě néng|might instead
        把一部分人|bǎ yī bù fèn rén|some people
        挡在门外。|dǎng zài mén wài。|shut outside
        讨论之后，|tǎo lùn zhī hòu，|after discussion
        阅览室|yuè lǎn shì|the reading room
        保留了|bǎo liú le|kept
        几张现场座位，|jǐ zhāng xiàn chǎng zuò wèi，|several walk-in seats
        并允许|bìng yǔn xǔ|and allowed
        工作人员|gōng zuò rén yuán|staff members
        协助预约。|xié zhù yù yuē。|to help with reservations
        试行的第一个月，|shì xíng de dì yī gè yuè，|in the first trial month
        有些座位|yǒu xiē zuò wèi|some seats
        偶尔空着，|ǒu ěr kōng zhe，|occasionally stood empty
        报表上的|bào biǎo shàng de|on the report
        利用率|lì yòng lǜ|the utilization rate
        不算最高，|bù suàn zuì gāo，|was not the highest
        但来访者|dàn lái fǎng zhě|but the visitors
        比以前|bǐ yǐ qián|compared with before
        更多样了。|gèng duō yàng le。|were more diverse
        我们后来|wǒ men hòu lái|we later
        重新写了|chóng xīn xiě le|rewrote
        评估标准：|píng gū biāo zhǔn：|the assessment criteria
        不仅计算|bù jǐn jì suàn|not only counting
        有多少人|yǒu duō shǎo rén|how many people
        坐下来，|zuò xià lái，|sat down
        也要了解|yě yào liǎo jiě|but also understanding
        谁原本|shuí yuán běn|who would otherwise
        没有机会进来。|méi yǒu jī huì jìn lái。|not have a chance to enter
        那几张|nà jǐ zhāng|those few
        没有预订的座位，|méi yǒu yù dìng de zuò wèi，|unreserved seats
        并非|bìng fēi|were not
        管理的漏洞，|guǎn lǐ de lòu dòng，|a management loophole
        而是|ér shì|but
        为不同生活方式|wèi bù tóng shēng huó fāng shì|for different ways of living
        留下的余地。|liú xià de yú dì。|room that had been left
    """, difficulty = Difficulty.HSK7),
    story("zh-seed-envelope", "信封里的种子", "Seeds in an envelope", """
        春天的交换会上，|chūn tiān de jiāo huàn huì shàng，|at the spring exchange event
        我收到|wǒ shōu dào|I received
        一个普通的信封。|yī gè pǔ tōng de xìn fēng。|an ordinary envelope
        里面|lǐ miàn|inside
        除了几粒种子，|chú le jǐ lì zhǒng zi，|besides a few seeds
        还装着|hái zhuāng zhe|there was also
        一张折了几次的纸。|yī zhāng zhé le jǐ cì de zhǐ。|a sheet folded several times
        种植者|zhòng zhí zhě|the grower
        没有承诺|méi yǒu chéng nuò|did not promise
        它们一定丰收，|tā men yī dìng fēng shōu，|they would certainly yield well
        反而|fǎn ér|but instead
        认真记下|rèn zhēn jì xià|carefully recorded
        哪一年|nǎ yī nián|in which year
        雨水太多、|yǔ shuǐ tài duō、|there had been too much rain
        哪一次|nǎ yī cì|on which occasion
        移栽过早，|yí zāi guò zǎo，|transplanting had happened too early
        以及|yǐ jí|and
        后来采取的办法。|hòu lái cǎi qǔ de bàn fǎ。|the steps taken afterwards
        读这些记录时，|dú zhè xiē jì lù shí，|while reading these records
        我忽然觉得，|wǒ hū rán jué de，|I suddenly felt
        自己接过的|zì jǐ jiē guò de|what I had taken over
        并不是|bìng bù shì|was not
        一份可以复制的答案，|yī fèn kě yǐ fù zhì de dá àn，|an answer that could simply be copied
        而是一段|ér shì yī duàn|but a period of
        仍在继续的尝试。|réng zài jì xù de cháng shì。|experimentation still continuing
        土地、|tǔ dì、|soil
        气候|qì hòu|climate
        与照料的方式|yǔ zhào liào de fāng shì|and ways of caring
        都会变化，|dū huì biàn huà，|all can change
        经验|jīng yàn|experience
        因此需要|yīn cǐ xū yào|therefore needs
        不断修正。|bù duàn xiū zhèng。|constant revision
        那年|nà nián|that year
        我只收获了|wǒ zhǐ shōu huò le|I harvested only
        少量果实，|shǎo liàng guǒ shí，|a few fruits
        却开始|què kāi shǐ|but began
        保持记录的习惯。|bǎo chí jì lù de xí guàn。|keeping records as a habit
        到了秋天，|dào le qiū tiān，|when autumn arrived
        我把|wǒ bǎ|I took
        留下的种子|liú xià de zhǒng zi|the seeds I had saved
        分给邻居，|fēn gěi lín jū，|and shared them with neighbors
        也附上|yě fù shàng|also attaching
        自己的观察。|zì jǐ de guān chá。|my own observations
        过去|guò qù|in the past
        我认为|wǒ rèn wéi|I thought
        分享知识|fēn xiǎng zhī shi|sharing knowledge
        就是|jiù shì|meant
        把正确的方法|bǎ zhèng què de fāng fǎ|the correct method
        告诉别人，|gào su bié rén，|telling it to others
        现在才发现，|xiàn zài cái fā xiàn，|now I have discovered
        承认不确定，|chéng rèn bù què dìng，|acknowledging uncertainty
        说明方法的适用条件，|shuō míng fāng fǎ de shì yòng tiáo jiàn，|explaining when a method applies
        同样|tóng yàng|is equally
        是负责任的分享。|shì fù zé rèn de fēn xiǎng。|responsible sharing
        信封很轻，|xìn fēng hěn qīng，|the envelope was light
        其中的信任|qí zhōng de xìn rèn|but the trust within it
        却不轻。|què bù qīng。|was not
    """, difficulty = Difficulty.HSK7),
    story("zh-translation-letter", "译文之外的声音", "The voice beyond the translation", """
        亲爱的同学：|qīn ài de tóng xué：|dear classmate
        你问我|nǐ wèn wǒ|you asked me
        为什么|wèi shén me|why
        没有把那封家书|méi yǒu bǎ nà fēng jiā shū|I did not take that family letter
        译得更流畅，|yì de gèng liú chàng，|and translate it more fluently
        我想了很久，|wǒ xiǎng le hěn jiǔ，|I thought for a long time
        才找到|cái zhǎo dào|before finding
        合适的解释。|hé shì de jiě shì。|a suitable explanation
        原文里|yuán wén lǐ|in the original text
        有些停顿|yǒu xiē tíng dùn|some hesitations
        并非|bìng fēi|were not
        表达能力不足，|biǎo dá néng lì bù zú，|a lack of expressive ability
        而是|ér shì|but
        写信人|xiě xìn rén|the writer
        不愿轻易|bù yuàn qīng yì|was unwilling lightly
        替对方|tì duì fāng|on the other person's behalf
        作出决定。|zuò chū jué dìng。|to make a decision
        如果|rú guǒ|if
        把这些犹豫|bǎ zhè xiē yóu yù|these hesitations
        全部删掉，|quán bù shān diào，|were all removed
        句子|jù zi|the sentences
        当然会|dāng rán huì|would certainly
        更加干净，|gèng jiā gān jìng，|be cleaner
        语气|yǔ qì|but the tone
        却可能|què kě néng|might
        变得强硬。|biàn de qiáng yìng。|become forceful
        我们学习翻译时，|wǒ men xué xí fān yì shí，|when we study translation
        经常|jīng cháng|often
        关注|guān zhù|we focus on
        信息有没有遗漏，|xìn xī yǒu méi yǒu yí lòu，|whether information has been omitted
        却容易|què róng yì|but easily
        忽略|hū lüè|overlook
        一个人|yī gè rén|a person's
        如何|rú hé|way of
        选择不开口。|xuǎn zé bù kāi kǒu。|choosing not to speak
        这并不意味着|zhè bìng bù yì wèi zhe|this does not mean
        所有不自然的句子|suǒ yǒu bù zì rán de jù zi|every unnatural sentence
        都应该保留，|dōu yīng gāi bǎo liú，|should be kept
        而是提醒我|ér shì tí xǐng wǒ|but reminds me
        先辨认|xiān biàn rèn|to first identify
        哪些笨拙|nǎ xiē bèn zhuō|which awkwardnesses
        属于文字，|shǔ yú wén zì，|belong to the wording
        哪些|nǎ xiē|and which
        属于关系。|shǔ yú guān xì。|belong to the relationship
        我留下的那一处|wǒ liú xià de nà yī chù|that one place I left unchanged
        也许|yě xǔ|perhaps
        仍有|réng yǒu|still has
        更好的译法，|gèng hǎo de yì fǎ，|a better translation
        但至少|dàn zhì shǎo|but at least
        我希望|wǒ xī wàng|I hope
        读者能够听见|dú zhě néng gòu tīng jiàn|readers can hear
        写信人的声音，|xiě xìn rén de shēng yīn，|the writer's voice
        而不只是|ér bù zhǐ shì|rather than only
        译者熟练的表达。|yì zhě shú liàn de biǎo dá。|the translator's polished expression
        等我们下次见面，|děng wǒ men xià cì jiàn miàn，|when we next meet
        不妨|bù fáng|why not
        把两个版本|bǎ liǎng gè bǎn běn|take the two versions
        放在一起|fàng zài yī qǐ|and put them side by side
        慢慢讨论。|màn màn tǎo lùn。|for a careful discussion
    """, difficulty = Difficulty.HSK7),
    story("zh-map-blank-space", "地图上的空白", "Blank space on a map", """
        为旧城区|wèi jiù chéng qū|for the old city district
        制作导览图时，|zhì zuò dǎo lǎn tú shí，|when making a visitor map
        设计团队|shè jì tuán duì|the design team
        最初|zuì chū|initially
        试图|shì tú|attempted to
        收录|shōu lù|include
        所有值得推荐的地点。|suǒ yǒu zhí de tuī jiàn de dì diǎn。|every place worth recommending
        资料越积越多，|zī liào yuè jī yuè duō，|as materials accumulated
        图面却|tú miàn què|the map itself instead
        越来越难读。|yuè lái yuè nán dú。|became harder and harder to read
        删去任何一处，|shān qù rèn hé yī chù，|removing any location
        似乎|sì hū|seemed
        都意味着|dōu yì wèi zhe|always to mean
        否定|fǒu dìng|rejecting
        某位居民的记忆。|mǒu wèi jū mín de jì yì。|a resident's memory
        争论持续数周后，|zhēng lùn chí xù shù zhōu hòu，|after weeks of argument
        一位老住户|yī wèi lǎo zhù hù|a longtime resident
        提出|tí chū|suggested
        留出一块空白，|liú chū yī kuài kòng bái，|leaving a blank area
        让使用者|ràng shǐ yòng zhě|letting users
        自行补充。|zì xíng bǔ chōng。|add their own information
        这个建议|zhè ge jiàn yì|the suggestion
        改变了|gǎi biàn le|changed
        项目的方向：|xiàng mù dì fāng xiàng：|the direction of the project
        地图|dì tú|the map
        不再|bù zài|no longer
        宣称|xuān chēng|claimed
        自己已经完整，|zì jǐ yǐ jīng wán zhěng，|to be complete
        而是|ér shì|but instead
        邀请|yāo qǐng|invited
        每个拿到它的人|měi gè ná dào tā de rén|everyone who received it
        继续参与。|jì xù cān yù。|to keep participating
        有人写下|yǒu rén xiě xià|some wrote down
        能躲雨的屋檐，|néng duǒ yǔ de wū yán，|eaves that offered rain shelter
        有人标出|yǒu rén biāo chū|some marked
        轮椅容易通过的路，|lún yǐ róng yì tōng guò de lù，|routes accessible to wheelchairs
        也有人|yě yǒu rén|and some
        只画了|zhǐ huà le|simply drew
        一棵树。|yī kē shù。|a tree
        这些补充|zhè xiē bǔ chōng|these additions
        未必|wèi bì|might not
        符合|fú hé|meet
        传统景点的定义，|chuán tǒng jǐng diǎn de dìng yì，|the conventional definition of attractions
        却呈现出|què chéng xiàn chū|but revealed
        生活在此的人|shēng huó zài cǐ de rén|the people living here's
        如何使用|rú hé shǐ yòng|ways of using
        这座城市。|zhè zuò chéng shì。|this city
        后来|hòu lái|later
        我们收集|wǒ men shōu jí|we collected
        不同版本，|bù tóng bǎn běn，|different versions
        发现|fā xiàn|and found
        所谓完整，|suǒ wèi wán zhěng，|that so-called completeness
        不是|bù shì|is not
        把细节|bǎ xì jié|taking details
        不断堆满，|bù duàn duī mǎn，|and continually filling a space
        而是|ér shì|but
        允许|yǔn xǔ|allowing
        尚未被看见的经验|shàng wèi bèi kàn jiàn de jīng yàn|experiences not yet seen
        拥有|yōng yǒu|to have
        进入公共叙述的机会。|jìn rù gōng gòng xù shù de jī huì。|a chance to enter the public narrative
        那块空白|nà kuài kòng bái|that blank space
        因此|yīn cǐ|therefore
        成了|chéng le|became
        整张地图|zhěng zhāng dì tú|on the whole map
        最有内容的部分。|zuì yǒu nèi róng de bù fèn。|the most meaningful part
    """, difficulty = Difficulty.HSK8),
    story("zh-repair-value", "修补留下的痕迹", "Traces left by repair", """
        修复展上，|xiū fù zhǎn shàng，|at a restoration exhibition
        一只陶碗|yī zhī táo wǎn|a ceramic bowl
        引起了|yǐn qǐ le|caught
        观众的争论。|guān zhòng de zhēng lùn。|the audience's debate
        裂缝|liè fèng|the crack
        已经修好，|yǐ jīng xiū hǎo，|had been repaired
        颜色却|yán sè què|but its color
        并未|bìng wèi|had not
        完全统一。|wán quán tǒng yī。|been completely matched
        有人认为|yǒu rén rèn wéi|some felt
        修复|xiū fù|restoration
        理应|lǐ yīng|should naturally
        消除损坏的痕迹，|xiāo chú sǔn huài de hén jì，|erase traces of damage
        否则|fǒu zé|otherwise
        便称不上|biàn chēng bù shàng|it could not count as
        恢复原貌。|huī fù yuán mào。|restoring the original appearance
        修复者|xiū fù zhě|the restorer
        却把|què bǎ|instead took
        工作记录|gōng zuò jì lù|the work records
        放在|fàng zài|and placed them beside
        碗的旁边，|wǎn de páng biān，|the bowl
        说明|shuō míng|explaining
        哪些部分|nǎ xiē bù fèn|which parts
        可以确认，|kě yǐ què rèn，|could be confirmed
        哪些|nǎ xiē|and which
        只是|zhǐ shì|were merely
        依据|yī jù|based on
        有限材料|yǒu xiàn cái liào|limited materials
        作出的推测。|zuò chū de tuī cè。|inferences that had been made
        他并非|tā bìng fēi|he was not
        赞美破损，|zàn měi pò sǔn，|praising breakage
        也不是|yě bù shì|nor was he
        拒绝美观，|jù jué měi guān，|rejecting beauty
        而是不愿|ér shì bù yuàn|but was unwilling
        让后来添加的东西|ràng hòu lái tiān jiā de dōng xi|to let later additions
        冒充|mào chōng|pass themselves off as
        从未改变的过去。|cóng wèi gǎi biàn de guò qù。|an unchanged past
        这让我想到|zhè ràng wǒ xiǎng dào|this made me think of
        我们整理|wǒ men zhěng lǐ|how we organize
        家族照片时|jiā zú zhào piān shí|family photographs
        常有的冲动：|cháng yǒu de chōng dòng：|and the urge we often have
        删掉模糊、|shān diào mó hú、|to remove blurriness
        补上缺口、|bǔ shàng quē kǒu、|fill in gaps
        把故事|bǎ gù shi|and make the story
        讲得圆满。|jiǎng de yuán mǎn。|sound complete
        清晰|qīng xī|clarity
        固然重要，|gù rán zhòng yào，|is certainly important
        但清晰|dàn qīng xī|but clarity
        不应|bù yīng|should not
        以抹平疑问|yǐ mǒ píng yí wèn|through smoothing over questions
        为代价。|wèi dài jià。|come at that cost
        某些痕迹|mǒu xiē hén jì|some traces
        提醒我们|tí xǐng wǒ men|remind us
        时间确实经过，|shí jiān què shí jīng guò，|that time has indeed passed
        也提醒|yě tí xǐng|and also remind
        观看的人|guān kàn de rén|the viewer
        区分|qū fēn|to distinguish
        保存下来的事实|bǎo cún xià lái de shì shí|facts that have survived
        与|yǔ|from
        后来赋予的解释。|hòu lái fù yǔ de jiě shì。|interpretations assigned later
    """, difficulty = Difficulty.HSK8),
    story("zh-return-letter", "给将要回乡的你", "To you, about to return home", """
        你说|nǐ shuō|you said
        离开多年以后，|lí kāi duō nián yǐ hòu，|after being away for years
        反而|fǎn ér|instead
        不知道|bù zhī dao|you did not know
        该怎样回去。|gāi zěn yàng huí qù。|how to return
        担心|dān xīn|you worry
        熟悉的街道|shú xī de jiē dào|familiar streets
        已经改名，|yǐ jīng gǎi míng，|have been renamed
        也担心|yě dān xīn|and also worry
        别人仍用|bié rén réng yòng|others will still use
        从前的眼光|cóng qián de yǎn guāng|their old view
        理解现在的你。|lǐ jiě xiàn zài de nǐ。|to understand who you are now
        我无法保证|wǒ wú fǎ bǎo zhèng|I cannot promise
        故乡|gù xiāng|your hometown
        一定会|yī dìng huì|will certainly
        接住|jiē zhù|hold
        所有期待，|suǒ yǒu qī dài，|every expectation
        却想告诉你|què xiǎng gào su nǐ|but want to tell you
        一个|yī gè|one
        最近的发现。|zuì jìn de fā xiàn。|recent discovery
        上个月|shàng gè yuè|last month
        回去时，|huí qù shí，|when I returned
        我找了很久|wǒ zhǎo le hěn jiǔ|I searched for a long time
        才找到|cái zhǎo dào|before finding
        旧学校的位置。|jiù xué xiào de wèi zhì。|the old school's location
        校门|xiào mén|the school gate
        早已拆掉，|zǎo yǐ chāi diào，|had long been removed
        旁边却|páng biān què|but beside it
        还留着|hái liú zhe|there remained
        一家文具店。|yī jiā wén jù diàn。|a stationery shop
        店主|diàn zhǔ|the owner
        不认识我，|bù rèn shi wǒ，|did not recognize me
        也没有|yě méi yǒu|and did not
        替我的怀念|tì wǒ de huái niàn|for my nostalgia
        提供|tí gōng|provide
        任何特别的回应。|rèn hé tè bié de huí yìng。|any special response
        但我们聊起|dàn wǒ men liáo qǐ|but we talked about
        放学时|fàng xué shí|at the end of the school day
        拥挤的路口，|yōng jǐ de lù kǒu，|the crowded intersection
        他说|tā shuō|and he said
        如今|rú jīn|these days
        孩子们|hái zi men|children
        还是|hái shì|still
        会在那里|huì zài nà lǐ|there
        等朋友。|děng péng you。|wait for friends
        那一刻|nà yī kè|at that moment
        我忽然明白，|wǒ hū rán míng bai，|I suddenly understood
        回去|huí qù|returning
        不必|bù bì|does not have to
        证明|zhèng míng|prove
        自己|zì jǐ|oneself
        仍然属于过去，|réng rán shǔ yú guò qù，|still belongs to the past
        也可以|yě kě yǐ|it can also
        只是|zhǐ shì|simply
        重新认识|chóng xīn rèn shi|be getting to know again
        一个|yī gè|a
        继续生活着的地方。|jì xù shēng huó zhe de dì fang。|place where life has continued
        你不需要|nǐ bù xū yào|you do not need to
        带着|dài zhe|carry
        标准答案|biāo zhǔn dá àn|a standard answer
        回家，|huí jiā，|when returning home
        带着|dài zhe|bring
        愿意倾听的心情|yuàn yì qīng tīng de xīn qíng|a willingness to listen
        就好了。|jiù hǎo le。|and that will be enough
    """, difficulty = Difficulty.HSK8),
    story("zh-unrecorded-silence", "记录里的沉默", "Silence in the record", """
        审阅|shěn yuè|while reviewing
        一份项目会议纪要时，|yī fèn xiàng mù huì yì jì yào shí，|a project's meeting minutes
        我注意到|wǒ zhù yì dào|I noticed
        所有决定|suǒ yǒu jué dìng|every decision
        都被表述为|dōu bèi biǎo shù wèi|was described as
        “一致通过”。|“yī zhì tōng guò”。|unanimously approved
        这与|zhè yǔ|this and
        我的现场记忆|wǒ de xiàn chǎng jì yì|my memory of being there
        并不完全吻合：|bìng bù wán quán wěn hé：|did not quite align
        有人|yǒu rén|some people
        明确表示支持，|míng què biǎo shì zhī chí，|expressed clear support
        有人|yǒu rén|some
        提出了|tí chū le|raised
        尚未得到回应的疑虑，|shàng wèi dé dào huí yìng de yí lǜ，|concerns that had not been answered
        还有人|hái yǒu rén|and others
        始终没有发言。|shǐ zhōng méi yǒu fā yán。|never spoke at all
        记录者解释说，|jì lù zhě jiě shì shuō，|the recorder explained that
        既然|jì rán|since
        最终没有人|zuì zhōng méi yǒu rén|ultimately no one
        坚持反对，|jiān chí fǎn duì，|persisted in opposing it
        这样概括|zhè yàng gài kuò|summarizing it this way
        并无不妥。|bìng wú bù tuǒ。|was not inappropriate
        问题恰恰在于，|wèn tí qià qià zài yú，|the problem lies precisely in
        沉默|chén mò|silence
        可能意味着|kě néng yì wèi zhe|may signify
        默认，|mò rèn，|acquiescence
        也可能|yě kě néng|but may also
        源于|yuán yú|stem from
        信息不足、|xìn xī bù zú、|insufficient information
        时间压力，|shí jiān yā lì，|time pressure
        或|huò|or
        对表达后果的顾虑。|duì biǎo dá hòu guǒ de gù lǜ。|concern about the consequences of speaking
        将这些差异|jiāng zhè xiē chā yì|taking these differences
        一并折算为同意，|yī bìng zhé suàn wèi tóng yì，|and converting them all into agreement
        固然|gù rán|certainly
        有助于|yǒu zhù yú|helps to
        形成简洁的文书，|xíng chéng jiǎn jié de wén shū，|produce concise documents
        却同时|què tóng shí|but at the same time
        删去了|shān qù le|removes
        决策过程中的|jué cè guò chéng zhōng de|from the decision-making process
        关键条件。|guān jiàn tiáo jiàn。|key conditions
        我并不主张|wǒ bìng bù zhǔ zhāng|I do not advocate
        逐字抄录|zhú zì chāo lù|transcribing every word of
        整场会议，|zhěng chǎng huì yì，|the whole meeting
        而是建议|ér shì jiàn yì|but suggest
        明确区分|míng què qū fēn|clearly distinguishing
        已经形成的共识|yǐ jīng xíng chéng de gòng shí|the consensus already reached
        与|yǔ|from
        仍待处理的分歧。|réng dài chǔ lǐ de fēn qí。|differences still requiring attention
        记录的可信度，|jì lù de kě xìn dù，|the credibility of a record
        并不取决于|bìng bù qǔ jué yú|does not depend on
        它看上去|tā kàn shàng qù|how it appears
        多么整齐，|duō me zhěng qí，|so orderly
        而取决于|ér qǔ jué yú|but depends on
        后来者|hòu lái zhě|whether later readers
        能否|néng fǒu|can
        据此理解|jù cǐ lǐ jiě|use it to understand
        结论|jié lùn|a conclusion
        是在怎样的限制下|shì zài zěn yàng de xiàn zhì xià|under what constraints
        被作出的。|bèi zuò chū de。|was reached
        保存不确定性，|bǎo cún bù què dìng xìng，|preserving uncertainty
        并非|bìng fēi|is not
        削弱决定的效力，|xuē ruò jué dìng de xiào lì，|weakening a decision's force
        恰恰是|qià qià shì|it is precisely
        让责任|ràng zé rèn|what makes responsibility
        有据可查的前提。|yǒu jù kě chá de qián tí。|possible to trace from evidence
    """, difficulty = Difficulty.HSK9),
    story("zh-river-measures", "河流的两种刻度", "Two ways to measure a river", """
        关于河流治理的报告|guān yú hé liú zhì lǐ de bào gào|the report on river management
        列出了|liè chū le|listed
        连续几年的|lián xù jǐ nián de|several consecutive years'
        监测数据，|jiān cè shù jù，|monitoring data
        据此说明|jù cǐ shuō míng|using it to show
        环境状况|huán jìng zhuàng kuàng|environmental conditions
        正在改善。|zhèng zài gǎi shàn。|were improving
        指标的变化|zhǐ biāo dì biàn huà|changes in the indicators
        有其明确的意义，|yǒu qí míng què de yì yì，|had clear significance
        但当|dàn dāng|but when
        调查者|diào chá zhě|researchers
        走访|zǒu fǎng|visited
        沿岸居民时，|yán àn jū mín shí，|residents along the banks
        却听到了|què tīng dào le|they instead heard
        另一种叙述。|lìng yī zhǒng xù shù。|another narrative
        老人|lǎo rén|the older residents
        记得|jì de|remembered
        哪些季节|nǎ xiē jì jié|in which seasons
        可以|kě yǐ|one could
        沿着浅滩|yán zhe qiǎn tān|along the shallows
        走到对岸，|zǒu dào duì àn，|walk to the opposite bank
        渔民|yú mín|fishers
        关心|guān xīn|cared about
        水位波动|shuǐ wèi bō dòng|fluctuations in water level
        如何改变|rú hé gǎi biàn|how they changed
        日常作业，|rì cháng zuò yè，|everyday work
        孩子们|hái zi men|and children
        则以|zé yǐ|used
        能否亲近河岸|néng fǒu qīn jìn hé àn|whether they could approach the bank
        来衡量|lái héng liáng|to judge
        变化。|biàn huà。|change
        这些经验|zhè xiē jīng yàn|these experiences
        不能|bù néng|cannot
        直接替代|zhí jiē tì dài|directly replace
        技术测量，|jì shù cè liáng，|technical measurements
        技术测量|jì shù cè liáng|but technical measurements
        也未必|yě wèi bì|do not necessarily
        能够穷尽|néng gòu qióng jìn|fully capture
        生活与河流的关系。|shēng huó yǔ hé liú de guān xì。|life's relationship with the river
        若把|ruò bǎ|if one treats
        两者|liǎng zhě|the two
        简单排列成|jiǎn dān pái liè chéng|as simply arranged into
        科学|kē xué|science
        与感受的对立，|yǔ gǎn shòu de duì lì，|versus feeling
        便会错过|biàn huì cuò guò|one misses
        真正值得追问的事情：|zhēn zhèng zhí de zhuī wèn de shì qing：|what is truly worth asking
        我们|wǒ men|we
        究竟|jiū jìng|exactly
        为谁|wèi shuí|for whom
        定义改善，|dìng yì gǎi shàn，|define improvement
        又让|yòu ràng|and allow
        哪些变化|nǎ xiē biàn huà|which changes
        进入了|jìn rù le|to enter
        可被评价的范围？|kě bèi píng jià de fàn wéi？|the scope of evaluation?
        更有解释力的报告，|gèng yǒu jiě shì lì de bào gào，|a report with greater explanatory power
        或许|huò xǔ|perhaps
        不是|bù shì|is not
        再添一张|zài tiān yī zhāng|adding yet another
        汇总表，|huì zǒng biǎo，|summary table
        而是|ér shì|but
        把不同尺度|bǎ bù tóng chǐ dù|taking different scales
        相互参照，|xiāng hù cān zhào，|and referring them to one another
        既说明|jì shuō míng|explaining both
        证据支持什么，|zhèng jù zhī chí shén me，|what the evidence supports
        也交代|yě jiāo dài|and also stating
        它尚未回答什么。|tā shàng wèi huí dá shén me。|what it has not yet answered
    """, difficulty = Difficulty.HSK9),
    story("zh-invisible-work", "没有署名的工作", "The work without a signature", """
        展览开幕以后，|zhǎn lǎn kāi mù yǐ hòu，|after the exhibition opened
        总结材料|zǒng jié cái liào|the summary materials
        把筹备过程|bǎ chóu bèi guò chéng|the preparations
        概括为|gài kuò wèi|were described as
        几项|jǐ xiàng|a few
        按时完成的任务。|àn shí wán chéng de rèn wù。|tasks completed on time
        然而|rán ér|however
        当我接手|dāng wǒ jiē shǒu|when I took over
        下一届的协调工作，|xià yī jiè de xié tiáo gōng zuò，|coordination for the next edition
        才发现|cái fā xiàn|only then did I discover
        那份清单|nà fèn qīng dān|that list
        几乎无法|jī hū wú fǎ|almost could not
        指导实际行动。|zhǐ dǎo shí jì xíng dòng。|guide actual action
        联系人|lián xì rén|the contact people
        为什么|wèi shén me|why
        要按|yào àn|in accordance with
        某种顺序|mǒu zhǒng shùn xù|a certain order
        沟通，|gōu tōng，|they needed to be contacted
        哪些承诺|nǎ xiē chéng nuò|which promises
        可以|kě yǐ|could
        写进邮件，|xiě jìn yóu jiàn，|be written into emails
        哪些分歧|nǎ xiē fēn qí|which disagreements
        需要|xū yào|needed
        先在私下澄清，|xiān zài sī xià chéng qīng，|to first be clarified privately
        都没有|dōu méi yǒu|none had
        留下说明。|liú xià shuō míng。|been explained in writing
        前任|qián rèn|my predecessor
        并非|bìng fēi|had not
        有意隐瞒，|yǒu yì yǐn mán，|deliberately concealed anything
        而是|ér shì|but
        长期积累的判断|cháng qī jī lěi de pàn duàn|long-accumulated judgments
        已成为|yǐ chéng wéi|had become
        近乎自然的反应，|jìn hū zì rán de fǎn yìng，|almost automatic responses
        连他自己|lián tā zì jǐ|even he himself
        也难以|yě nán yǐ|found it hard to
        逐一命名。|zhú yī mìng míng。|name them one by one
        这类工作|zhè lèi gōng zuò|this kind of work
        不一定|bù yī dìng|does not necessarily
        产生|chǎn shēng|produce
        可独立陈列的成果，|kě dú lì chén liè de chéng guǒ，|results that can be displayed independently
        却维系着|què wéi xì zhe|yet sustains
        成果得以出现的条件。|chéng guǒ dé yǐ chū xiàn de tiáo jiàn。|the conditions that make results possible
        如果评价|rú guǒ píng jià|if assessment
        只追踪|zhǐ zhuī zōng|only tracks
        最终交付的东西，|zuì zhōng jiāo fù de dōng xi，|the things finally delivered
        便容易|biàn róng yì|it easily
        把协调、|bǎ xié tiáo、|treats coordination
        倾听|qīng tīng|listening
        与预先化解冲突的努力|yǔ yù xiān huà jiě chōng tū de nǔ lì|and efforts to resolve conflict in advance
        视作|shì zuò|as
        可有可无的附属品。|kě yǒu kě wú de fù shǔ pǐn。|dispensable extras
        我后来|wǒ hòu lái|I later
        修改了|xiū gǎi le|revised
        交接文档，|jiāo jiē wén dàng，|the handover document
        不仅记录|bù jǐn jì lù|not only recording
        做了什么，|zuò le shén me，|what had been done
        也尽量说明|yě jǐn liàng shuō míng|but also explaining as far as possible
        为什么这样做。|wèi shén me zhè yàng zuò。|why it was done that way
        承认|chéng rèn|acknowledging
        难以计量的劳动，|nán yǐ jì liàng de láo dòng，|labor that is hard to quantify
        不是|bù shì|is not
        取消标准，|qǔ xiāo biāo zhǔn，|abandoning standards
        而是|ér shì|but
        使标准|shǐ biāo zhǔn|making standards
        更接近|gèng jiē jìn|closer to
        真实的合作。|zhēn shí de hé zuò。|real collaboration
    """, difficulty = Difficulty.HSK9),
)
