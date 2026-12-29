# Galaxia

Explore the galaxy, discover new stars and planets. Command your ship through space hazards.

## Galaxy generation

The galaxy is generated as a set of stars arranged in spiral arms around a central bulb.

### Number of stars

Real galaxies count billions of stars.

The generation using 200 000 stars is possible and show nice visual results.
 
![A galaxy of 200k stars](misc/generated-200k-stars.jpg)

However, handling a such number of stars is not reasonable in terms of computation / memory. 
Reducing it to 20 000 stars gives a sufficient a background for rendering the global galaxy context.

![A galaxy of 20k stars](misc/generated-20k-stars.jpg)
 
### Notable stars

In the game we only consider 200 stars, called "notable stars".
