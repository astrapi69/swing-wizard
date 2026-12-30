## Change log
----------------------

Version 3-SNAPSHOT
-------------

CHANGED:

- this version needs Java 25, which makes it a new major version; 2.1 is the last one for Java 17
- update of gradle to new version 9.9.4
- update of gradle plugins: spotless to version 8.12.0, version-catalog-update to 1.1.3, lombok to 9.8.3, and versions
  to 0.67.0 under its new id 'io.github.ben-manes.versions'
- update of dependency lombok to new version 1.18.48, which is needed at compile time only
- Spotless keeps the license header, and tagRelease calls git itself
- update of dependency swing-base-components to new major version 5.3.1, whose module is named
  io.github.astrapisixtynine.swing.base.components, and model-data to 3.2.1
- update of test dependencies junit-jupiter to version 6.1.3, file-worker to 21.1 and silly-io to 5.0
- update of dependency state-pattern to new version 7.1
- the dependency on swingx-all is gone: no class used it, and every consumer got its 1.5 MB on the runtime
  class path (#11)
- releases go to Maven Central through the Central Portal, as in the rest of the family: the
  `com.gradleup.nmcp` plugin uploads, the maintainer releases each deployment in the Portal, and a
  `RELEASE-*` tag runs the new `publish.yml`, which signs with the signing subkey that the secret
  `GPG_KEY_ID` names. An upload leaves only from CI, a release only from its tag; a half-configured key
  and a release without a key are refused. The OSSRH this project published to is shut down: its settings
  are gone, the build no longer needs `ossrhUsername` and `ossrhPassword` to start, and snapshots resolve
  from the Central Portal's snapshot repository. `tagRelease` refuses a SNAPSHOT version
- the `-javadoc.jar` holds the documentation of the library. The build left the library's own packages out
  of it, so the jars of 2 and 2.1 are empty. An error or a warning of javadoc now breaks the build
- `AbstractWizardModel.setAllValid()` says in its documentation what it does: it leaves the flag for finish
  as it is
- the javadoc jar holds no web fonts any more, which made it about 4 MB larger; the pages use the fonts of the system

REMOVED:

- the gradle plugins license and grgit, and with the license plugin the file LICENSE.txt in the jar, a template that
  named neither the year nor the owner

FIXED:

- a `NavigationState` allows the steps its name lists: `CANCEL` allowed to go on and not to cancel,
  `CANCEL_FINISH` allowed to go back and on and neither to cancel nor to finish, and `NEXT_CANCEL_FINISH`
  allowed to go back and not to cancel, because their values stood in another order than the fields

Version 2.1
-------------

ADDED:

- new module-info.java file for modularization
- new libs.versions.toml file for new automatic catalog versions update

CHANGED:

- update of JDK to newer version 17
- update gradle to new version 8.9
- update of dependency lombok version to 1.18.34
- update of gradle-plugin dependency with id 'com.github.ben-manes.versions' to new patch version 0.51.0
- update of gradle-plugin dependency with id 'org.ajoberstar.grgit' to new patch version 5.2.2
- update of gradle-plugin dependency with id 'io.freefair.lombok' to new patch version 8.6
- update of gradle-plugin dependency with id 'com.diffplug.spotless' to new beta version 7.0.0.BETA1
- update of dependency swing-base-components to new version 2.4
- update of dependency model-data to new version to 3.1
- update of test dependency file-worker version to 17.3
- update of test dependency silly-io to new version to 3.1
- improve of javadoc

Version 2
-------------

ADDED:

- new gradle plugin dependency com.diffplug.spotless:spotless-plugin-gradle in version 6.11.0

CHANGED:

- update of JDK to newer version 11
- update gradle to new version 7.5.1
- update of gradle plugin dependency io.freefair.gradle:lombok-plugin to new version 6.5.1
- update of gradle plugin dependency com.github.ben-manes.versions.gradle.plugin to new version 0.43.0
- update of dependency model-data to new minor module version 2.1
- update of test dependency file-worker version to 11.4
- update of test dependency junit-jupiter-api to new patch version 5.9.1

Version 1
-------------

ADDED:

- new CHANGELOG.md file created
- all relevant classes from swing-components repository

Notable links:
[keep a changelog](http://keepachangelog.com/en/1.0.0/) Don’t let your friends dump git logs into
changelogs
