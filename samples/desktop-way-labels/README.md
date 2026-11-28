# Desktop street labels

The images were generated with the same font and street paths on Windows using headless JDK 21. The left column uses a Java2D text layout as a reference.

### Before

![Street labels before the patch](before.png)

### After

![Street labels after the patch](after.png)

From the repository root, run the commands below on the original and patched versions of TextStroke. The demo writes the output to the filename in the last argument.

```sh
javac -encoding UTF-8 -d repro-classes mapsforge-map-awt/src/main/java/org/mapsforge/map/awt/graphics/TextStroke.java samples/desktop-way-labels/WayLabelRepro.java
java -Djava.awt.headless=true -cp repro-classes WayLabelRepro result.png
```
