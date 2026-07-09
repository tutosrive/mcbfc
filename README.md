# Copy text from FencedCode (on [markwon](https://github.com/noties/Markwon/) [v4.6.2](https://mvnrepository.com/artifact/io.noties.markwon/core/4.6.2))

I'm developing a tool for developers and I need to add a custom layout just for "Fenced Code"
elements
the "Custom Layout" that I wanna add is there, a simple TextView inside a HorizontalScroller and a
ImageButton (to render the _Copy Icon_).

It's so simple because is a test ... Anyway, with this you can:

1. Customize how render the Fenced Code (Block Code)
2. Add logic to manage that element (like methods to copy that code ...)
3. Render markwon inside a RecyclerView (so fast) better that a simple TextView

---

## Previews

<image height="200" src="./githubAssets/p1.png"/>
<image height="200" src="./githubAssets/p2.png"/>
[Video testing](https://raw.githubusercontent.com/tutosrive/mcbfc/master/githubAssets/p3.mp4)

## How run?

1. Check your Gradle version, use the v9.4.1 (if you use a local, else ignore and use this wrapper)
2. Check that you have Java 21 (and make sure that includes KOTLIN)

### Clone and run

3. Clone

```shell
git clone https://github.com/tutosrive/mcbfc.git
```

3.1 Go to folder "mcbfc"

```shell
cd mcbfc
```

4. Choose:
    - Expert User: Just use any console and build (assembleRelease) by your way
    - Stupid User (like me): Open Android Studio and build (Release)

## License

Licensed under the [GNU General Public License v3.0](./LICENSE) license.

_[@tutosrive](https://github.com/tutosrive)_
