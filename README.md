# gtbc-spelllib-shim

NeoForge 1.21.1 shim mod that fixes the crash:

```
java.lang.NoClassDefFoundError: com/gametechbc/spelllib/entity/GSLScreenShakeEntity
at ...gtbcs_geomancy_plus...ResonatePillarEntity.performOwnShockwave(...)
```

Cause: `gtbcs_geomancy_plus` 1.1.0 was compiled against SpellLib 1.3.1+ but the
pack ships `gtbcs_spell_lib` 3.x, where this class no longer exists.

The shim re-provides an inert `GSLScreenShakeEntity` with the constructor
overloads Geomancy uses. It is invisible, silent, never saved and self-discards.

**Remove this jar if you downgrade SpellLib to 1.x** (that branch already contains
the real class).

Builds happen automatically via GitHub Actions on every push; artifacts land in
[Releases](../../releases).
