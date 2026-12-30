# Galaxia

Explore the galaxy, discover new stars and planets. Command your ship through space hazards.

## Galaxy structure and generation

The galaxy is generated as a set of stars arranged in spiral arms around a central bulge where resides a hudge black hole.
The exists other kind of galaxy structure (ellipsis or irregular) but this one the most common.

### Star typology

In the model, we consider the following types of stars based on astronomical classifications :

* Massive Blue (O and B class) : These stars are very young, living only about 1 to 10 million years.
  They are extremely rare, born in and residing within the outer arms of spiral galaxies.
  They are huge, massive, intensely blue, and fiercely hot and energetic (over 10,000 K).

* White and Yellow-White (A and F class) :
  Stars of this type have longer lifespans (500 million to 2 billion years).
  They are uncommon and reside in the outer and spiral arms of galaxies.
  They are large white or yellow-white stars (6,000 to 10,000 K).

* Yellow (G class) :
  This class contains yellow (around 6,000 K) stars with lifespans of about 10 billion years, like the Sun.
  They reside primarily in the main disk of galaxies.

* Orange Dwarf (K class) :
  Orange dwarfs are long-lived (15 to 70 billion years) and cooler (around 4,000 K)
  stars that reside throughout the middle zones of galaxies.

* Red Dwarf (M class) :
  These stars are small, cool (around 3,000 K), and have potential lifetimes spanning
  hundreds of billions to trillions of years. They are the most abundant stars and can
  be found everywhere in a galaxy, peaking near the interior.

* Red Giant (M class) :
  This class covers aging stars (1 to 12 billion years old) with cool surfaces
  (around 3,000 K) that have swollen into unstable red giants and supergiants.
  They are heavily concentrated near the galactic bulge.

### Number of stars

Real galaxies count billions of stars.

The generation using 200 000 stars is possible and show nice visual results.
 
![A galaxy of 200k stars](misc/generated-200k-stars.jpg)

However, handling a such number of stars is not reasonable in terms of computation / memory. 
Reducing it to 20 000 stars gives a sufficient a background for rendering the global galaxy context.

![A galaxy of 20k stars](misc/generated-20k-stars.jpg)
 
### Notable stars

In the game we only consider 200 stars, called "notable stars".
