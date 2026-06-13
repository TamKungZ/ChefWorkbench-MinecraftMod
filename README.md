# Chef's Workbench

Minecraft mod project for Chef's Workbench.

- Mod ID: `cheftworkbench`
- Minecraft: `1.20.1`
- Loader: Forge `47.4.0`
- Java: `17`
- Gradle: `8.14.3`

The repository follows the version-per-loader layout used by the `sdvf`
project. The first target is in `forge-1.20.1`; additional targets can be added
as sibling directories later.

Build from the repository root:

```powershell
.\build-all.ps1
```

Or build the Forge project directly:

```powershell
cd forge-1.20.1
.\gradlew.bat build
```

Final game textures live under
`forge-1.20.1/src/main/resources/assets/cheftworkbench/textures/block`.
Editable source artwork remains in `.source`.

Report bugs and request features on the
[GitHub issue tracker](https://github.com/TamKungZ/ChefWorkbench-MinecraftMod/issues).
