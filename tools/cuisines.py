# Cuisines: the extra foods and dishes each one brings. The ordinary foods stay in
# every cuisine. recipes.py reads this; edit here, then run recipes.py.

# id: title shown in the dropdown
CUISINES = {
    "american": "American", "mexican": "Mexican", "italian": "Italian", "indian": "Indian", "chinese": "Chinese",
    "japanese": "Japanese", "korean": "Korean", "mediterranean": "Mediterranean", "thai": "Thai", "filipino": "Filipino",
}

# id: (name, group, allergens, kind, emoji, amount, cuisines)
FOODS = {
    "salsa": ("Salsa", "Sauces & spices", [], "plant", "💃", "2 tablespoons", ["mexican"]),
    "sourcream": ("Sour cream", "Protein & dairy", ["Dairy"], "animal", "🥄", "1 tablespoon", ["mexican"]),
    "blackbeans": ("Black beans", "Protein & dairy", [], "plant", "⚫", "1/2 cup", ["mexican"]),
    "pizzasauce": ("Pizza sauce", "Sauces & spices", [], "plant", "🥫", "3 tablespoons", ["italian"]),
    "mozzarella": ("Mozzarella", "Protein & dairy", ["Dairy"], "animal", "⚪", "1/4 cup", ["italian"]),
    "basil": ("Basil", "Vegetables", [], "plant", "🌱", "3 leaves", ["italian", "thai"]),
    "paneer": ("Paneer", "Protein & dairy", ["Dairy"], "animal", "🟨", "1/2 cup cubes", ["indian"]),
    "roti": ("Roti", "Grains", ["Gluten"], "plant", "🫓", "1", ["indian"]),
    "dal": ("Yellow dal", "Protein & dairy", [], "plant", "🟡", "1/4 cup dry", ["indian"]),
    "idlibatter": ("Idli batter", "Grains", [], "plant", "🥟", "1 cup", ["indian"]),
    "currypowder": ("Mild curry powder", "Sauces & spices", [], "plant", "🌶️", "1/2 teaspoon", ["indian", "thai"]),
    "ghee": ("Ghee", "Protein & dairy", ["Dairy"], "animal", "🫙", "1 teaspoon", ["indian"]),
    "noodles": ("Wheat noodles", "Grains", ["Gluten"], "plant", "🍜", "1 small bundle", ["chinese", "japanese", "korean"]),
    "soysauce": ("Soy sauce", "Sauces & spices", ["Soy", "Gluten"], "plant", "🍶", "1 teaspoon", ["chinese", "japanese", "korean", "filipino"]),
    "ginger": ("Ginger", "Vegetables", [], "plant", "🫚", "a small piece", ["chinese", "japanese", "thai"]),
    "nori": ("Nori sheets", "Vegetables", [], "plant", "⬛", "1 sheet", ["japanese", "korean"]),
    "sushirice": ("Sushi rice", "Grains", [], "plant", "🍙", "1/3 cup dry", ["japanese"]),
    "edamame": ("Edamame", "Protein & dairy", ["Soy"], "plant", "🫛", "1/2 cup", ["japanese"]),
    "seaweedsnack": ("Seaweed snacks", "Vegetables", ["Sesame"], "plant", "🟩", "1 small pack", ["korean"]),
    "sesameoil": ("Sesame oil", "Sauces & spices", ["Sesame"], "plant", "🛢️", "1 teaspoon", ["korean", "chinese"]),
    "beansprouts": ("Bean sprouts", "Vegetables", [], "plant", "🌾", "1/2 cup", ["korean", "thai", "chinese"]),
    "pita": ("Pita", "Grains", ["Gluten"], "plant", "🥙", "1", ["mediterranean"]),
    "feta": ("Feta", "Protein & dairy", ["Dairy"], "animal", "🔲", "2 tablespoons", ["mediterranean"]),
    "falafel": ("Falafel", "Protein & dairy", ["Sesame", "Gluten"], "plant", "🧆", "3 pieces", ["mediterranean"]),
    "ricenoodles": ("Rice noodles", "Grains", [], "plant", "🥢", "1 small bundle", ["thai", "filipino"]),
    "coconutmilk": ("Coconut milk", "Sauces & spices", [], "plant", "🥥", "1/3 cup", ["thai", "filipino"]),
    "lime": ("Lime", "Fruit", [], "plant", "🍋", "1 wedge", ["thai", "mexican"]),
    "garlic": ("Garlic", "Vegetables", [], "plant", "🧄", "1 small clove", ["filipino"]),
    "vinegar": ("Vinegar", "Sauces & spices", [], "plant", "🧴", "2 teaspoons", ["filipino"]),
    "pandesal": ("Pandesal", "Grains", ["Gluten", "Dairy", "Egg"], "animal", "🥖", "1 or 2", ["filipino"]),
    "longganisa": ("Longganisa (pork)", "Meat & seafood", ["Soy", "Gluten"], "pork", "🌭", "2 small", ["filipino"]),
}

# Ordinary dishes that also belong to a cuisine.
TAGS = {
    "american": ["Grilled cheese", "Turkey sandwich", "PB banana sandwich", "Mac and cheese with peas",
                 "Ham and cheese sandwich", "Bacon and egg toast", "Banana oatmeal", "Cereal and milk",
                 "Apple dippers", "Loaded baked potato"],
    "mexican": ["Cheese quesadilla", "Bean tacos", "Beef tacos", "Chicken quesadilla", "Bean and cheese wrap"],
    "italian": ["Tomato pasta", "Pasta salad", "Zucchini tomato pasta", "Chicken pasta", "Broccoli cheese pasta"],
    "indian": ["Apple oats"],
    "chinese": ["Egg fried rice", "Chicken fried rice", "Tofu veggie stir-fry"],
    "mediterranean": ["Hummus snack box", "Chickpea salad", "Lentil soup", "Olive hummus wrap"],
}

B, L, S, D = "breakfast", "lunch", "snack", "dinner"
_RICE = ("If your rice isn't cooked yet, put 1/3 cup dry rice and 2/3 cup water in a small pot, bring to a boil, "
         "cover, and simmer on low for 18 minutes. ")
_COOL = "Let it cool until it is just warm before serving."
_BOIL = ("Bring a small pot of water to a boil on high heat. Add the noodles and cook for the time on the packet, "
         "stirring so they don't stick. Drain them in a strainer and rinse briefly with water. ")

# (name, foods, meals, effort, cuisine, instructions)
DISHES = [
    ("Burrito bowl", ["rice", "blackbeans", "corn", "salsa"], [L, D], 3, "mexican", _RICE + "Drain and rinse the beans and corn. Heat them in a small pan for 3 to 4 minutes. Put the rice in a bowl and add the beans and corn. Spoon the salsa on top. " + _COOL),
    ("Bean tostadas", ["tortilla", "blackbeans", "lettuce", "sourcream"], [L, D], 2, "mexican", "Heat a dry pan on medium. Cook the tortilla 2 minutes on each side until crisp. Drain the beans, microwave them for 1 minute and mash them. Wash and shred the lettuce. Spread the beans on the tortilla and add lettuce and sour cream."),
    ("Salsa scrambled eggs", ["egg", "salsa", "tortilla"], [B], 2, "mexican", "Beat the egg in a bowl with a fork. Heat a little oil in a pan on medium-low. Cook the egg, pushing it gently, until no runny bits are left. Warm the tortilla for 30 seconds on each side. Fill it with the egg and salsa and fold it."),
    ("Mango lime cup", ["mango", "lime"], [S, B], 1, "mexican", "Wash the mango and cut the fruit off the big flat seed. Peel it and cut it into small cubes. Squeeze the lime wedge over it. Mix and keep it cold."),
    ("Mini pizza toast", ["bread", "pizzasauce", "mozzarella"], [L, S, D], 2, "italian", "Turn on the toaster oven or broiler. Toast the bread lightly. Spread on the pizza sauce. Sprinkle on the mozzarella. Broil for 2 to 3 minutes, watching closely, until the cheese bubbles. Let it cool, then cut it into squares."),
    ("Basil mozzarella pasta", ["pasta", "mozzarella", "basil", "tomato"], [L, D], 3, "italian", "Boil a small pot of water with a pinch of salt. Cook the pasta for the time on the box until soft, then drain it. Wash the tomato and basil and chop them small. Put the pasta back in the warm pot with 1 teaspoon of olive oil. Stir in the tomato, basil and mozzarella. " + _COOL),
    ("Caprese snack cup", ["mozzarella", "tomato", "basil"], [S], 1, "italian", "Wash the tomato and basil. Cut the tomato into small pieces. Tear the basil. Cut the mozzarella into small cubes if it isn't shredded. Mix it all in a cup with a drop of olive oil."),
    ("Italian fruit yogurt", ["yogurt", "berries", "banana"], [B], 1, "italian", "Wash the berries and peel the banana. Cut the fruit small. Spoon the yogurt into a bowl. Put the fruit on top."),
    ("Dal rice", ["dal", "rice", "ghee"], [L, D], 3, "indian", _RICE + "Rinse the dal in a strainer. Put it in a pot with 1 cup of water and a pinch of turmeric if you have it. Bring to a boil, then simmer on low for 30 minutes, stirring now and then, until very soft. Mash it with a spoon and add a tiny pinch of salt. Pour it over the rice and add the ghee. " + _COOL),
    ("Paneer roti roll", ["roti", "paneer", "cucumber"], [L, D], 2, "indian", "Cut the paneer into thin sticks. Heat a little oil in a pan on medium and cook the paneer for 2 minutes on each side until lightly golden. Wash the cucumber and cut thin sticks. Warm the roti in a dry pan for 30 seconds on each side. Lay the paneer and cucumber on it and roll it up."),
    ("Idli", ["idlibatter"], [B, S], 3, "indian", "Grease the idli plates with a little oil. Stir the batter once and spoon it into the cups. Put 1 inch of water in a pot or steamer and bring it to a boil. Set the plates inside, cover and steam for 10 to 12 minutes until a knife comes out clean. Wait 5 minutes, then scoop them out with a wet spoon. " + _COOL),
    ("Mild curry potatoes and peas", ["potato", "peas", "currypowder", "roti"], [L, D], 3, "indian", "Wash and peel the potato and cut it into small cubes. Boil it in water for 10 minutes until soft, then drain. Heat 1 teaspoon of oil in a pan on low and stir in the curry powder for 20 seconds. Add the potato and peas with a splash of water and cook 4 minutes. Warm the roti and serve it on the side. " + _COOL),
    ("Curd rice", ["rice", "yogurt", "cucumber"], [L, S], 1, "indian", "Use cooked rice that has cooled. Mash it a little with a spoon. Stir in the yogurt. Wash and finely chop the cucumber and mix it in. Add a tiny pinch of salt and keep it cold."),
    ("Veggie noodles", ["noodles", "carrot", "peas", "soysauce"], [L, D], 3, "chinese", "Wash and peel the carrot and cut it into thin sticks. " + _BOIL + "Heat 2 teaspoons of oil in a pan on medium. Cook the carrot and peas for 4 minutes. Add the noodles and soy sauce and toss for 2 minutes. " + _COOL),
    ("Egg drop soup", ["egg", "corn", "ginger"], [L, D, S], 3, "chinese", "Bring 2 cups of water to a boil in a small pot. Add the corn and a thin slice of ginger and simmer for 3 minutes. Beat the egg in a cup. Stir the soup in one direction and slowly pour in the egg. Cook 1 minute until the egg strands are firm. Take out the ginger and add a tiny pinch of salt. Let it cool well before serving."),
    ("Ginger rice porridge", ["rice", "ginger", "chicken"], [B, D], 3, "chinese", "Put 1 cup of cooked rice and 2 cups of water in a pot. Add a thin slice of ginger. Bring to a boil, then simmer on low for 20 minutes, stirring often, until thick and soft. Shred the cooked chicken very small and stir it in for 3 minutes. Take out the ginger. " + _COOL),
    ("Sesame cucumber sticks", ["cucumber", "sesameoil"], [S], 1, "chinese", "Wash the cucumber. Cut it into thin sticks. Toss the sticks with a few drops of sesame oil. Keep them cold."),
    ("Rice balls", ["sushirice", "nori"], [L, S], 3, "japanese", "Rinse the sushi rice until the water is almost clear. Put it in a small pot with a little more water than rice, bring to a boil, cover and simmer on low for 15 minutes. Let it rest 10 minutes, then cool until you can touch it. Wet your hands with salty water. Press the rice into small balls or triangles. Wrap a strip of nori around each."),
    ("Cucumber sushi rolls", ["sushirice", "nori", "cucumber"], [L, S, D], 3, "japanese", "Rinse the sushi rice, then simmer it covered in a little more water than rice for 15 minutes and let it cool until warm. Wash the cucumber and cut thin sticks. Lay the nori on a board, shiny side down. Spread a thin layer of rice on it, leaving a strip at the far edge empty. Put cucumber across the middle and roll tightly. Wet a knife and cut the roll into bite-size pieces."),
    ("Edamame snack cup", ["edamame"], [S], 2, "japanese", "Bring a small pot of water to a boil. Add the edamame and cook for 4 minutes. Drain and rinse with cold water. For young children, take the beans out of the pods and cut them in half. Pack them in a cup."),
    ("Tamago rice bowl", ["rice", "egg", "soysauce"], [B, D], 2, "japanese", "Warm the cooked rice in the microwave for 1 minute. Beat the egg with a few drops of soy sauce. Cook it in a lightly oiled pan on medium-low, folding it over, until no runny bits are left. Slice it into strips. Put the strips on the rice. " + _COOL),
    ("Mild bibimbap", ["rice", "egg", "carrot", "beansprouts", "sesameoil"], [L, D], 3, "korean", _RICE + "Wash and peel the carrot and cut thin sticks. Boil the bean sprouts for 3 minutes, then drain them. Cook the carrot in a little oil for 4 minutes. Cook the egg in the same pan until the yolk is firm. Put the rice in a bowl, arrange everything on top and add the sesame oil. " + _COOL),
    ("Seaweed rice bites", ["rice", "seaweedsnack", "sesameoil"], [L, S, B], 1, "korean", "Use warm cooked rice. Stir in the sesame oil and a tiny pinch of salt. Crush the seaweed snacks and mix most of them in. Wet your hands and roll small balls. Roll them in the rest of the seaweed."),
    ("Sesame noodles", ["noodles", "cucumber", "sesameoil", "soysauce"], [L, D], 2, "korean", "Wash the cucumber and cut thin sticks. " + _BOIL + "Toss the noodles with the sesame oil and soy sauce. Put the cucumber on top. Cut the noodles with clean scissors for a young child."),
    ("Korean egg roll", ["egg", "carrot"], [B, S], 2, "korean", "Peel and grate a little carrot. Beat the egg with the carrot. Heat a lightly oiled pan on low. Pour in a thin layer and, when almost set, roll it to one side with a spatula. Cook 2 more minutes until no runny egg is left. Let it cool and cut it into slices."),
    ("Falafel pita", ["pita", "falafel", "lettuce", "yogurt"], [L, D], 2, "mediterranean", "Heat the falafel as the packet says, usually about 15 minutes in an oven at 400°F (200°C). Wash and shred the lettuce. Warm the pita for 30 seconds and open the pocket. Cut the falafel in half. Fill the pita with falafel and lettuce and spoon in the yogurt."),
    ("Greek snack box", ["feta", "cucumber", "olives", "pita"], [L, S], 1, "mediterranean", "Wash the cucumber and cut it into half-moons. Check the olives have no pits and cut them in half. Cut the pita into triangles. Break the feta into small pieces. Pack everything in a box and keep it cold."),
    ("Feta egg pita", ["pita", "egg", "feta", "spinach"], [B], 2, "mediterranean", "Wash and chop the spinach. Cook it in a lightly oiled pan for 1 minute. Add the beaten egg and stir until no runny bits are left. Stir in the feta. Warm the pita and fill it."),
    ("Peanut noodles", ["ricenoodles", "peanutbutter", "cucumber", "lime"], [L, D], 2, "thai", _BOIL + "In a bowl, stir the peanut butter with 2 tablespoons of warm water and a squeeze of lime until smooth. Toss the noodles in the sauce. Wash the cucumber, cut thin sticks and put them on top. Cut the noodles with clean scissors for a young child."),
    ("Mild coconut curry rice", ["rice", "coconutmilk", "currypowder", "carrot", "peas"], [L, D], 3, "thai", _RICE + "Wash and peel the carrot and cut it into small pieces. Heat 1 teaspoon of oil in a pot on low and stir in the curry powder for 20 seconds. Add the coconut milk, carrot and 1/4 cup of water. Simmer for 12 minutes until the carrot is soft, adding the peas for the last 3 minutes. Spoon it over the rice. " + _COOL),
    ("Coconut mango rice", ["rice", "coconutmilk", "mango"], [B, S], 2, "thai", "Put 1 cup of cooked rice and the coconut milk in a small pot. Cook on low for 5 minutes, stirring, until creamy. Peel the mango, cut it off the seed and dice it. Spoon the rice into a bowl and add the mango. " + _COOL),
    ("Lime fruit salad", ["watermelon", "pineapple", "lime"], [S], 1, "thai", "Cut the watermelon off the rind and pick out the seeds. Cut the watermelon and pineapple into small pieces. Squeeze the lime over them. Mix and keep cold."),
    ("Arroz caldo", ["rice", "chicken", "ginger", "garlic"], [B, L, D], 3, "filipino", "Peel the garlic and chop it very small. Heat 1 teaspoon of oil in a pot on low and cook the garlic for 1 minute. Add 1 cup of cooked rice, 2 cups of water and a thin slice of ginger. Simmer for 20 minutes, stirring often, until thick. Shred the cooked chicken and stir it in for 3 minutes. Take out the ginger. " + _COOL),
    ("Chicken adobo rice", ["rice", "chicken", "soysauce", "vinegar", "garlic"], [L, D], 3, "filipino", _RICE + "Peel and chop the garlic. Heat 1 teaspoon of oil in a pan on medium-low and cook the garlic for 1 minute. Add the cooked chicken in small pieces, the soy sauce, vinegar and 1/4 cup of water. Simmer for 8 minutes until hot and saucy. Spoon it over the rice. " + _COOL),
    ("Longganisa garlic rice", ["longganisa", "rice", "garlic"], [B, D], 3, "filipino", "Put the longganisa in a pan with a splash of water, cover and cook on medium-low for 8 minutes. Uncover and cook 5 to 7 minutes, turning, until browned and 165°F in the middle. Move them out and cut them in half the long way, then small. Cook chopped garlic in the pan for 1 minute. Add cooked rice and stir for 3 minutes. " + _COOL),
    ("Pandesal with cheese", ["pandesal", "cheese"], [B, S], 1, "filipino", "Cut the pandesal open. Put the cheese inside. Close it. Warm it for 15 seconds in the microwave if your kid likes it soft."),
    ("Vegetable pancit", ["ricenoodles", "carrot", "peas", "soysauce", "garlic"], [L, D], 3, "filipino", "Soak or boil the rice noodles as the packet says, then drain them. Wash and peel the carrot and cut thin sticks. Peel and chop the garlic. Heat 2 teaspoons of oil in a pan and cook the garlic for 1 minute. Add the carrot and peas and cook 4 minutes. Add the noodles and soy sauce and toss until hot. " + _COOL),
]
