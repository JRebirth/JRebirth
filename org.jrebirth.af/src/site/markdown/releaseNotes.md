<head><title>Release Notes</title></head> 

Release Notes
==============

12.0.1 — (pending Maven Central)
-----------------------------------------

This release fixes **jrebirth-maven-plugin** artifacts published as **12.0.0** on Maven Central, which shipped an empty mojo descriptor (`<mojos/>`) and omitted `text2fx` / `ecore2fx` goals. Version **12.0.1** rebuilds the plugin with descriptor validation (`PluginDescriptorGoalsTest`) and `skipErrorNoDescriptorsFound=false`.

Site downloads for release **${jrebirth.latest.release.version}** (development line `${project.version}`):

- `downloads/jrebirth-ai-kit-${jrebirth.latest.release.version}.zip` — AI kit for coding agents
- `downloads/jrebirth-${jrebirth.latest.release.version}.zip` — library JARs (+ sources) for offline use

8.6.0 - Release 2018-06-06
-----------------------------------------

This release fixes some bugs and introduces some new features like JRebirth modules, JRebirth maven plugin, bean generation using annotation and ecore file, basic rest services.

- Improve ModelConfig enhancement [#219](https://github.com/JRebirth/JRebirth/issues/219)<br/>
Add custom object type manage by Model Component

- Wave are marked handled before all handlers have terminated regression [#218](https://github.com/JRebirth/JRebirth/issues/218)<br/>
Fix the way wave handlers works

- Open MultiCommand API to add hook enhancement [#216](https://github.com/JRebirth/JRebirth/issues/216)<br/>
Improve Command API to be able to made fine customizations

- Add support for headless unit tes enhancement [#215](https://github.com/JRebirth/JRebirth/issues/215)<br/>
It's now possible to launch JRebirth UI test in headless mode

- processWave can be no more called bug [#213](https://github.com/JRebirth/JRebirth/issues/213)<br/>
Fix processWave usage

- Allow to manage forced WaveType prefix enhancement [#212](https://github.com/JRebirth/JRebirth/issues/212)<br/>
Manage DO_ prefix according to JRebirth parameter

- WaveListeners never notified on cancelled and destroyed bug [#207](https://github.com/JRebirth/JRebirth/issues/207)<br/>
Fix WaveListeners calls

- Website links doesn't work bug [#206](https://github.com/JRebirth/JRebirth/issues/206)<br/>
Fix all website links

- Calling returnData in the release method might result in a NullPointerException in AbstractComponent enhancement [#204](https://github.com/JRebirth/JRebirth/issues/204)<br/>
Fix potential NPE

- Auto Generate Smart Beans feature [#189](https://github.com/JRebirth/JRebirth/issues/189)<br/>
Its now possible to generate JavaFX beans using annotation ot from an ecore file with a maven plugin

- Manage Stage icons for Application feature [#161](https://github.com/JRebirth/JRebirth/issues/161)<br/>
Allow to cutomize stage icons of the application

- Refactor AbstractJrbRunnable enhancement [#120](https://github.com/JRebirth/JRebirth/issues/120)<br/>
Improve code related to Runnable

- Add jrebirth-maven-plugin feature  [#31](https://github.com/JRebirth/JRebirth/issues/31)<br/>
Add customMaven plugin used to generate some code



8.5.0 - Release 2016-09-13
-----------------------------------------

This release fixes some bugs and introduces some API changes (method renamed), it was performed on the 8.x branch.


- ConcurrentModificationException when launching a wave bug [#202](https://github.com/JRebirth/JRebirth/issues/202)<br/>
A list was 100% synchronized


- Add gradle support to 'processor' module enhancement [#199](https://github.com/JRebirth/JRebirth/issues/199)<br/>
WHen building application using gradle the annoation processor as fully operational


- Homegenize NullView & NullController usage enhancement [#196](https://github.com/JRebirth/JRebirth/issues/196)<br/>
Clean some code to have same pattern for NullView and NullController


- Merge @LinkComponent & @LinkInnerComponent enhancement [#195](https://github.com/JRebirth/JRebirth/issues/195)<br/>
Unify annotation to have a clearer API


- Simplify API: remove get and set prefix enhancement [#194](https://github.com/JRebirth/JRebirth/issues/194)<br/>
Shorten all getters and setters methods to have a fluent like API


- Manage ShowView and HideView WaveType with annotation enhancement [#193](https://github.com/JRebirth/JRebirth/issues/193)<br/>
Purify management if SHowView and HideView wave events to be simple and more efficient


- Switch to markdown for documentation enhancement [#192](https://github.com/JRebirth/JRebirth/issues/192)<br/>
Startong now e can write all website documentation using markdown instead of Xdoc


- Replace JRAF-INF/module.xml feature  [#190](https://github.com/JRebirth/JRebirth/issues/190)<br/>
Generate Java code instead of XML file to parse, it's faster at runtime


- Allow to retrieve all components implementing same interface feature [#188](https://github.com/JRebirth/JRebirth/issues/188)<br/>
Add convenient method to retrieve several components using same alues for their key part


- Split parameters feature  [#187](https://github.com/JRebirth/JRebirth/issues/187)<br/>
Allow to categorize each JRebirth parameters, thus they could be grouped into an editable suer interface


- Improve usability of InnerComponent enhancement [#176](https://github.com/JRebirth/JRebirth/issues/176)<br/>
Refactor the InnerComponent API, works for all component and not only Models.


- Modularize Showcase feature [#162](https://github.com/JRebirth/JRebirth/issues/162)<br/>
Create a new Demo application that is loading several JRebirth modules, each one will load a sample showcase



8.0.5 - Release 2016-01-10
-----------------------------------------

This release fixes some bugs, it was performed on the hotfixes branch.


-  Add preStop and postStop methods to perform custom task when exiting app [#184](https://github.com/JRebirth/JRebirth/issues/184)<br/>
Extend Application API to better handle application closure.


- Manage OnAction for MenuItem [#183](https://github.com/JRebirth/JRebirth/issues/183)<br/>
Improve management of Annotation Event Handler to support edge cases.



8.0.4 - Release 2015-10-06
-----------------------------------------

This release fixes some bugs, it was performed on the hotfixes branch.


- WebView can't be created into JTP [#140](https://github.com/JRebirth/JRebirth/issues/140)<br/>
WebView require to be created into JAT, thus a custom fiels has been added for all Model to force them to prepare their view into JAT.


- Equality between multitonKey and ClassKey (with same classField) bug [#165](https://github.com/JRebirth/JRebirth/issues/165)<br/>
Fix polymorphic call, a ClassKey can never be equals to a MultitonKey


- Improve @OnWave usage [#172](https://github.com/JRebirth/JRebirth/issues/172)<br/>
Improve annotation management, now right method is called sooner.


- Manage .otf font [#173](https://github.com/JRebirth/JRebirth/issues/173)<br/>
Vision of the future to also support otf font (currently they don't work well)


- Sanitize Model hierarchy (Default, Simple, FXML) [#174](https://github.com/JRebirth/JRebirth/issues/174)<br/>
Some differences were existing within all kind of Models, now they have the same lifecycle.


- Add @AutoRelease annotation [#175](https://github.com/JRebirth/JRebirth/issues/175)<br/>
This new annotation allow to disable the auto-releasing of Model when their root node had been removed from its parent.


- LinkComponent with bad keypart [#177](https://github.com/JRebirth/JRebirth/issues/177)<br/>
LinkComponent was adding an empty string key part that should be considered as null.



8.0.3 - Release 2015-08-27
-----------------------------------------

This release fixes some migration bugs and add few new features.

- Allow to customize FXMLControllerBuilder [#164](https://github.com/JRebirth/JRebirth/issues/164)<br/>
A new JRebirth Parameter has been added to allow customization of the FXMLController Factory


- Displaying multiple FXML models (with same classField) [#159](https://github.com/JRebirth/JRebirth/issues/159)<br/>
It's now possible to load several instances of a FXMLModel by using FXMLParams.


- The listener attached rootNode parent property is never removed [#156](https://github.com/JRebirth/JRebirth/issues/156)<br/>
Fix a memory leak, release listener when rootNode is removed from parent.


- InitInternalInnerComponents() is called twice for Model [#155](https://github.com/JRebirth/JRebirth/issues/155)<br/>
Remove a duplicate call to initInternalInnerComponents method.


- Key.create() can instantiate a classKey if the first KeyPart is empty [#154](https://github.com/JRebirth/JRebirth/issues/154)<br/>
Fix an issue already resolved into 7.x branch and badly merged.


To be able to extend DisplayModelWaveBean. [#153](https://github.com/JRebirth/JRebirth/issues/153)<br/>
Allow to extend existing command more easily, now a Wave can embed several WaveBeans that can be grabbed by any Command.


8.0.2 - Release 2015-06-23
-----------------------------------------

This release add two minor improvements and fixes sample archetype.

- Fix archetype generation [#152](https://github.com/JRebirth/JRebirth/issues/152)<br/>
Fix version used by sample module, it was using old snapshot version.


- Active pack200 for showcases [#151](https://github.com/JRebirth/JRebirth/issues/151)<br/>
Re-active pack200 for showcases modules, it was broken since Java8 migration.


- Add lookup method into FXMLComponent [#149](https://github.com/JRebirth/JRebirth/issues/149)<br/>
Add convenient methods used to search a given node loaded from a fxml file.


8.0.1 - Release 2015-03-17
-----------------------------------------

This release adds some new features and fixes some small troubles.

- Add Exception Handler to Wave feature [#142](https://github.com/JRebirth/JRebirth/issues/142)<br/>
An exception handler can be attached to WaveType to handle unplanned cases or generic ones.


- Improve Service Return Wave enhancement [#141](https://github.com/JRebirth/JRebirth/issues/141)<br/>
Allow to send an empty wave even when the service task return void.


- WebView can't be create into JTP bug [#140](https://github.com/JRebirth/JRebirth/issues/140)<br/>
 WebView is the only node that require to be created into JAT, add a flag into Models to force view creation into JAT.


- Modules don't work with JWS bug [#139](https://github.com/JRebirth/JRebirth/issues/139)<br/>
Module.xml files are now correctly loaded when using Java WebStart.


- SimpleModel should be released too bug [#138](https://github.com/JRebirth/JRebirth/issues/138)<br/>
Allow to release SimpleModel when its root node is no more displayed into the current scene (like other Models).


- Undefined waves are consumed before all handlers (running into JTP and JAT) are processed bug [#137](https://github.com/JRebirth/JRebirth/issues/137)<br/>
Add the WaveHandled status to declare that all handlers have been performed, WaveConsumed is set when all handlers have been triggered.


- Component Interface Management feature [#107](https://github.com/JRebirth/JRebirth/issues/107)<br/>
Allow to manage Component declaration using an Interface (use the Module engine and AnnotatedComponentFactory in background).


8.0.0 - ["Music Sounds Better With You"](https://www.youtube.com/watch?v=JdeMvR--ICk) Release 2015-01-14
-----------------------------------------

The 8.x series requires Java 8.
This version introduces some useful enhancements and new concepts like Behaviors and Modules.


- Get a new fresh FXML instance per FXMLModel [#126](https://github.com/JRebirth/JRebirth/issues/126)<br/>
It's now possible to get 1000 times the same fxml to 1000 different nodes.


- Add Multimap [#118](https://github.com/JRebirth/JRebirth/issues/118)<br/>
Add a custom MultiMap implementation.


- Add Reference Command [#116](https://github.com/JRebirth/JRebirth/issues/116)<br/>
Allow to manage command with custom beans to chain them in an easy and convenient way (support all thread types).


- Add Behavior Map into Component [#115](https://github.com/JRebirth/JRebirth/issues/115)<br/>
Add Behavior objects to enhance any Component.


- Replace WaveBuilder by Smart Wave [#114](https://github.com/JRebirth/JRebirth/issues/114)<br/>
Improve internal API to be more convenient.


- Add @RootNodeClass [#112](https://github.com/JRebirth/JRebirth/issues/112)<br/>
Allow to use annotation to define CSS class.


- Fix method reference usage for event handler  [#111](https://github.com/JRebirth/JRebirth/issues/111)<br/>
This issue will not be fixed because it's a Java 8 bug, method should be overridden to force the rela object type.


- EventAdapter with default methods [#110](https://github.com/JRebirth/JRebirth/issues/110)<br/>
Use Java 8 default methods to be more convenient.


- EventTypeEnum should be moved into their own file [#109](https://github.com/JRebirth/JRebirth/issues/109)<br/>
Extract all enumeration to facilitate their reusability.


- OnKey annotation should handle several OnKey.KeyType value [#108](https://github.com/JRebirth/JRebirth/issues/108)<br/>
Fix an API issue reltaed to OnKey annotation.


- Allow Resource declaration into enum [#106](https://github.com/JRebirth/JRebirth/issues/106)<br/>
Re-introduce a nice way to declare resources using an Enumeration.


- Allow repeatable annotations [#104](https://github.com/JRebirth/JRebirth/issues/104)<br/>
Allow to repeat several annoation thanks to Java8 feature.


- Simplify Service Callback WaveType [#100](https://github.com/JRebirth/JRebirth/issues/100)<br/>
Service callback method is note more easy to use.


- Manage WaveData through MultiCommand stack [#75](https://github.com/JRebirth/JRebirth/issues/75)<br/>
WaveData are now copied throught the whole MultiCommand stack.


- Manage Multi Module [#34](https://github.com/JRebirth/JRebirth/issues/34)<br/>
Allow to use different jars as module that will define custom components (CSM).


- Replace InnerModel by InnerComponent [#8](https://github.com/JRebirth/JRebirth/issues/8)<br/>
InnerComponent are more generic than InnerModel and their lifecycle have been reveiwed.


7.7.5 - ["Dark Horse"](https://www.youtube.com/watch?v=0KSOMA3QBU0) Release 2014-10-13
-----------------------------------------

This version is a maintenance release that fixes a regression (not entirely fixed by 7.7.4) that throw an exception when trying to release some memory.

- ConcurrentModificationException On StackModel [#136](https://github.com/JRebirth/JRebirth/issues/136)<br/>
The error was thrown by StackModel component when trying to release some models, it was a fatal bad coding practice.....<br />


7.7.3 - ["Radioactive"](https://www.youtube.com/watch?v=ktvTqknDobU) Release 2014-09-20
-----------------------------------------

This version is a maintenance release that fixes several troubles listed below, obviously all these changes have been ported to 8.x branch.

- All FXML model shall use naming convention [#121](https://github.com/JRebirth/JRebirth/issues/121)<br/>
DefaultFXMLModel now automatically load FXML file that share the same base name.<br />

- Manage Multiple Image Location [#122](https://github.com/JRebirth/JRebirth/issues/122)<br/>
Images, fonts and styles can now be accessed from different default folders.<br />

- Add Environment Variable Support [#123](https://github.com/JRebirth/JRebirth/issues/123)<br/>
Environment variable resolution is now possible for all JRebirth parameters.<br />

- FXMLModel should be released too [#124](https://github.com/JRebirth/JRebirth/issues/124)<br/>
FXMLModel are now also released from memory (like othr Models) when their rootNode it not linked to the current scene.<br />

- Improve release method [#125](https://github.com/JRebirth/JRebirth/issues/125)<br/>
Annotated method with @OnRelease are called when the JRebirth component is released.<br />

- Add Exception to JRebirth log level [#127](https://github.com/JRebirth/JRebirth/issues/127)<br/>
A special log level is now active to throw an exception.<br />

- Properties files not loaded with Java Webstart [#128](https://github.com/JRebirth/JRebirth/issues/128)<br/>
Properties files were not correctly load when launching applications with Java Webstart, JWS classpath is now scanned at boot-up to search and load them.<br />

- Don't check the first key part [#129](https://github.com/JRebirth/JRebirth/issues/129)<br/>
The first key part was checked and could could lead to misrepresentation of Component Key.<br />

- Add string values for log message not formatted [#130](https://github.com/JRebirth/JRebirth/issues/130)<br/>
When log messages are not resolved, the logged message now include the message key and values (if any).<br />

- Showcase compilation error [#131](https://github.com/JRebirth/JRebirth/issues/131)<br/>
JRebirth compilation with Jdk 7 was using a bootclasspath hack, now it relies on a custom Maven profile.<br />

- Fix Archetype usage [#135](https://github.com/JRebirth/JRebirth/issues/135)<br/>
Fix usage of JRebirth archetype and pdate command line described into the tutorial page.<br />


7.7.2 - ["Paradise City"](https://www.youtube.com/watch?v=Rbm6GXllBiw) Release 2014-05-31
-----------------------------------------

This version fix a regression introduced with newer resource engine, it was backported from 8.x branch.

- NPE when using LocalImage without ImageExtension [#117](https://github.com/JRebirth/JRebirth/issues/117)<br/>
The newer resource engine has introduced a NPE when LocalImage are used without an ImageExtension defined (it's retrieved from filename).<br />

- Fix all Demo application<br />
Some slides were broken due to negative cycle duration produced by a negative randomized number.<br />
Fix also all stable version.<br />
 

7.7.1 - ["Palladium"](https://www.youtube.com/watch?v=Eo4-_9OE3YA) Release 2014-03-31
-----------------------------------------

This version provides some enhancements

- Manage dynamic resources [#48](https://github.com/JRebirth/JRebirth/issues/48)<br/>
Resource Management has been improved by retaining all resources by their toString ResourceParams object.<br />
Moreover same parameters are now only retained once.<br />
New Resource Item usage will be available with 8.0.0 version using Java 8 features.

- Add Annotation for common phase of components [#51](https://github.com/JRebirth/JRebirth/issues/51)<br/>
It's now possible to add method by using one of these annotations: @BefeoreInit, @AfterInit, @OnRelease.<br />
You can use @MethodPriority to define a custom call order or @SkipAnnotation to avoid usage of them for performance consideration.

- Component injection [#96](https://github.com/JRebirth/JRebirth/issues/96)<br/>
You can use @Component on any Component field to automatically inject another component, this injection is performed during component initialization phase.

- Simplify FXML usage - [#98](https://github.com/JRebirth/JRebirth/issues/98)<br/>
DefaultFXMLModel will now load by default the fxml file that has the same name of the model class name (and at the same location).

- Improve Simple Model - [#103](https://github.com/JRebirth/JRebirth/issues/103)<br/>
Simple now supports auto instantiation of the root node according to generic type used, it also supports @RootNodeId annotation for SimpleModel.

- @OnXXX are broken into 7.7.0 [#99](https://github.com/JRebirth/JRebirth/issues/99)<br/>
A regression had been introduced into 7.7.0 due to package refactoring, Event handler annotations are not operational into 7.7.0 but fixed into 7.7.1

- Rename execute Command method [#105](https://github.com/JRebirth/JRebirth/issues/105)<br/>
This API change is a cosmetic one because "execute" has a sad connotation and is now replaced by "perform".


API Changes

- AbstractSimpleModel.prepareNode() => AbstractSimpleModel.initSimpleView()

- Command.execute(Wave) => Command.perform(Wave)


7.7.0 - ["Wanna Rock"](https://www.youtube.com/watch?v=SRwrg0db_zY) Release 2014-02-09
-----------------------------------------

The first version of the  7.x.x branch that only supports Java 7


- Allow Service to call a command to handle its result - [#94](https://github.com/JRebirth/JRebirth/issues/94)<br/>
It's now possible to define a command that will be called asynchronously when the service task has terminated.<br/>
You can use one of the following method:<br/>
	- void registerCallback(final WaveType callType, final WaveType responseType, final Class<? extends Command> returnCommandClass)
	- void registerCallback(final WaveChecker waveChecker, final WaveType callType, final WaveType responseType, final Class<? extends Command> returnCommandClass)


- Customize Thread used when handling a Wave - [#92](https://github.com/JRebirth/JRebirth/issues/92)<br/>
It's now possible to use @runInto annoation to define the thread to use when handling a wave.
ie:
@OnWave("mySuperWave")
@RunInto(RunType.JTP, RunnablePriority.Highest)
public void handleIt(Object myFirstParam, Wave wave){


- Allow the possibility to specify a WaveChecker for the registerCallback method - [#91](https://github.com/JRebirth/JRebirth/issues/91)<br/>
Add some method to allow usage of WaveChecker also for registerCallback methods (already done  for listen methods)


- Bad usage of immutable list bug - [#90](https://github.com/JRebirth/JRebirth/issues/90)<br/>
Collections.emptyList() was misused into DefaultFXMLModel, thanks to [Regis](https://groups.google.com/forum/#!topic/jrebirth-users/OPdytZz1oKY) to have found this bug


- Publish to Maven Central deployment - [#89](https://github.com/JRebirth/JRebirth/issues/89)<br/>
JRebirth artifacts is now pushed on Maven Central repository


- Retrieve model from different KeyParts (but same content) - [#88](https://github.com/JRebirth/JRebirth/issues/88)<br/>
Each JRebirth Component can now use object that embed @KeyGenerator annotation to define how unique string key will be generated


- ServiceTask state set to success even if the task actually fails - [#87](https://github.com/JRebirth/JRebirth/issues/87)<br/>
ServiceTask will set the wave status to failed if it fails itself


- TaskTrackerService is broken - [#86](https://github.com/JRebirth/JRebirth/issues/86)<br/>
This is not a bug for Java 7u51


- WAVE_HANDLER_METHOD_REQUIRED failure - [#85](https://github.com/JRebirth/JRebirth/issues/85)<br/>
A custom log was badly formatted, error message is also improved to facilitate trouble diagnosis


- Check WaveContract when sending a Wave - [#84](https://github.com/JRebirth/JRebirth/issues/84)<br/>
When a wave is sent, its wave contract will be checked in developer mode


- Improve All Object Model - [#69](https://github.com/JRebirth/JRebirth/issues/69)<br/>
All object model have been refactored and homogenized


- Add @OnWave feature - [#50](https://github.com/JRebirth/JRebirth/issues/50)<br/>
It's now possible to define wave handler method by using the @OnWave annotation



0.7.6 - ["Testarossa Autodrive"](https://www.youtube.com/watch?v=YWIX3UuWdxo‎) Release - 2013-11-30
-----------------------------------------

This version provides several threading enhancements.


- Manage Thread Pool Size Parameter  [#82](https://github.com/JRebirth/JRebirth/issues/82)<br/>
 You can now define your ration by setting the threadPoolSizeRatio parameter, the rule is threadPoolSizeRatio x nb of available processor	 


- WaveItem is now an abstract class [#79](https://github.com/JRebirth/JRebirth/issues/79)<br/>
 It forces the addition of brackets to define a nested class, thanks to Christophe from dooApp.


- Add a second Thread Pool [#77](https://github.com/JRebirth/JRebirth/issues/77)<br/>
 The second Thread Pool is named HPTP (High Priority Thread Pool). It will run jobs that have an higher priority
 than those currently running into all JTP slots


- Manage Runnable Priority [#76](https://github.com/JRebirth/JRebirth/issues/76)<br/>
  All Command and ServiceTask are now supporting Priority by using @RunInto and @Priority annotations
  or dedicated constructor.


- Improve JIT enhancement [#45](https://github.com/JRebirth/JRebirth/issues/45)<br/>
 JRebirth Internal Thread has been improved to reduced waiting and sleeping time in order to be more reactive and support Task Priority.


- Add JRebirth Preloader [#29](https://github.com/JRebirth/JRebirth/issues/29)<br/>
 A module has been added to show a JRebirth preloader splash when launching application with Java WebStart
 It's also possible to call the preloader programmatically by calling the preloadAndLaunch method.


- Provide concise UI view [#9](https://github.com/JRebirth/JRebirth/issues/9)<br/>
 This issue was fixed in a previous released by adding AbstractSimpleModel class.



0.7.5 - ["Aerodynamite"](https://www.youtube.com/watch?v=9FMDb6PBpIM) Release - 2013-09-30
-----------------------------------------

This version provides several priceless enhancements, you should consider migration.

- Force callCommand to use right WaveBean class feature<br/>
Now the callCommand require to use the right WaveBean type according to the command class used


- Allow to catch orphan waves feature &amp; Improve WaveBean usability duplicate<br/>
Orphan waves will be caught by an handler that could be parameterized, the default one will throw a RuntimeException only if DeveloperMode is activated  


- Manage default services feature<br/>
The service component has now a fully operational service task used to follow progression with binding.  
A bug was also fixed that was leading to a pause into the JIT waiting the result of the service. Now services are fully parallelized (running into JTP) and don't block the JIT.  
Thanks to Antoine for having disclosed [this problem](https://groups.google.com/d/msg/jrebirth-users/pFp4HcGzvpI/4RPI3ZXNiLUJ "Antoine's explanation") (related to dead code).  


- Add resource parameter support<br/>
All resources can be parameterized into JRebirth properties files.


- Provide Undo/Redo support<br/>
An Undo/Redo module has been added to demonstrate that Command layer is versatile and can manage complex workflow.  
A Showcase has been also added and deployed on the website: [Undo/Redo Showcase](showcases/UndoRedo.html "UndoRedo Showcase").   
Thanks to Bastien for [bug fix](https://github.com/JRebirth/JRebirth/pull/65 "Bastien's Pull Request").


- Allow Wave filtering according to a filter Data<br/>
When a component listen a generic wave, it will receive all waves even those related to other components.  
Now it's possible add a filter (defined as a callback) to receive only right waves.  
A sample is available into the StackModel component (of components module).


- Allow customization of component instantiation<br/>
It's now possible to define its own factory class in order to build JRebirth top-level components (Command, Service, Model).  
For example you can plug a injector (like Guice) into your factory to build a outstanding pluggable software.  


- Bad Wave Contract Check with several parameters<br/>
When application is start with developerMode parameter to true, all wave handler method are checked at runtime, this feature is now fully operational


- Boolean Property is not overridable bug fix<br/>
The default value of some parameters couldn't be updated by properties file, it's fixed


- Override programmatically a Parameter<br/>
It's now possible to override programmatically a parameter by calling the define method, parameters values will be set according to this order : default, properties file, define call.


- Only service method that return nothing (void) will not send a return wave<br/>
Service method that return null will send a return wave with the null value.


- Provide i18 Support<br/>
Now it's possible to manage l10n properties files to translate your application 


- Provide Smart logging capabilities<br/>
Internal log are now localized, and use log markers. Custom hook has been added to support line number for log back 


- Add getFXMLController method<br/>
Add this method into AbstractFXMLModel class to allow getting the FXML controller 


- Introduce JRebirth Runnable Priority<br/>
Priority can be set for Commands and Service Task and any runnable run into JIT and JTP 



0.7.4 - Core Release - 2013-07-22
---------------------------------

This version must be used instead of 0.7.3 because a lot of API changes and bug fixes is provided.  
JRebirth's Team is growing and we are now proud to have our own Forge plugin to build application faster (Thanks to [Raj](/team-list.html#jr3) & [Guru](/team-list.html#jr4))


- API changes, a lot of method have been rename to have a more concise name<br/>
CustomXXX method have been replaced, and now in example you just need to implement initModel instead of customInitialize method.


- Manage Image & StyleSheet as Resources feature<br/>
It's now possible to load these resources with JRebvith resource engine it's also possible to use them as JRebirth properties.


- Properties that define default folder for images and style sheets have been added<br/>
By default images and style sheets will be loaded from these folder .


- Parameterize Default CSS File feature<br/>
Define a default CSS file to load if none have been defined.


- Parameterize Application Name<br/>
Application name shown into the title bar of the stage can be parameterized as a properties instead of overriding the Application method getApplicationTitle.


- Provide Event Annotation for view's root node feature<br/>
We can now attach event handler on the view's root node by using a View annotation.


- Define id of the view's root node with an annotation<br/>
Add @RootNodeId annotation to define id of the view's root node.


- Manage default bindable object<br/>
Each Model class manage a default object and provides specific method to bound all properties.


- Improve internal commands<br/>
Internal command such AttachCommand and DetachCommand have been improved to be more robust.


- Fix a regression related to fonts preloading<br/>
Font preloading had been broken and so fixed.


- Fix deadlock generator<br/>
While using runInto method, deadlocks can occured in some specific cases, everything goes right now :)


- Improve overall concurrency<br/>
Some parts have been refactored to improve race condition with AtomicBoolean.	 


0.7.3 - 'Doc&Site' version - 2013-04-03
---------------------------------------

- JRebirth is now available on [Maven Central](https://central.sonatype.com/search?q=g:org.jrebirth.af) repository hosted by bintray.


- JRebirth has now its own Logo (Special Thanks to [XoXi](http://www.xoxi.fr)).


- JRebirth provides a real Zip archive with all important files (also available in tar.gz and tar.bz2)


- JRebirth Web site is now entirely generated with Maven Doxia engine.<br/>
	All documentation is written with Doxia and could be updated on GitHub.<br/>
	Every one can send a pull request to add information or to correct mistakes.<br/>
	PDF Documentation is delayed or will be manually built.


- The website is now managed with rolling version:

	- [www.jrebirth.org](http://www.jrebirth.org) for latest stable version
	
	- [latest.jrebirth.org](http://latest.jrebirth.org) for latest development version
	
	- [sites.jrebirth.org](http://sites.jrebirth.org) will list all versions (current and archives)


- Javadoc API (and other reports) follow the same rules:

	- [api.jrebirth.org](http://api.jrebirth.org) Javadoc for latest stable version (all modules mixed)
	
	- [latest-api.jrebirth.org](http://latest-api.jrebirth.org) Javadoc for latest development version (all modules mixed)
	
	- [api-core.jrebirth.org](http://api-core.jrebirth.org) Javadoc for latest stable version of core module only
	
	- [latest-api-core.jrebirth.org](http://latest-api-core.jrebirth.org) Javadoc for latest development version of core module only


- JRebirth Catalog used to declare JRebirth archetype is now available online for each version.<br/>
The latest one is available here :  [Latest catalog](http://latest.jrebirth.org/archetype/jrebirth-catalog.xml)


0.7.2 - Fix version - 2013-02-22
--------------------------------

- JRebirth Maven Repository is up to date
Artifactory server was sometimes offline due to a lot of file corruption, Jenkins had broken a lot of build due to severals Java (64bit) VM fatal errors.


- Update archetype to 0.7.2 version
The 0.7.2 archetype has been upgraded to fit with new command and application classes


- Add OnAction annotation
JRebirth provides a new feature that allow handling events with annotation, a sample is available here : [Annotation Junit tests](https://github.com/JRebirth/JRebirth/tree/12.x-dev/org.jrebirth.af/core/src/test/java/org/jrebirth/af/core/ui/annotation).


- Add Touch and Gesture events
All newest touch and gesture event handlers have been added (with annotation and standard way)


- Manage @RunInto
Thread management are now configurable with annotation, you can still use class inheritance


- Impossible to retrieve a component from ready method
Main facades had a bug in their own lifecycle, everything is ok now, (Special Thanks to Heiko who send his remarks on mailing list)


- Manage Multiple Stage
A feature has been added to manage Stage (open, close etc...) with a command and a service


- Improve Wave Contract
WaveType usage has been improved (most convenient ot use)


- Provide FXMLModel
FXML integration has been simplified, you can just use a FXMLModel with a fxml file, check a sample here : [FXML Junit test](https://github.com/JRebirth/JRebirth/tree/12.x-dev/org.jrebirth.af/core/src/test/java/org/jrebirth/af/core/ui/fxml).


- Merge Event Tracking with new Logging way
Internal logger has been discarded, and internal event tracker has been upgraded, it allows JRebirth Analyzer tool to replay all JRebirth events to analyze application behaviour


- Add JRebirth properties management
A new mechanism to load properties has been created, it allows to use custom parameters (JRebirth already use some customizable properties)


- Refactor Resources Management
Usage of resources has been improved (font, colors, parameters), check sample test classes to learn more : [JUnit Tests](https://github.com/JRebirth/JRebirth/tree/12.x-dev/org.jrebirth.af/core/src/test/java/org/jrebirth/af/core/resource).


- Improve site deployment
JRebirth Maven web site has been repaired, it provides Javadoc API, you should visit these urls : [api.jrebirth.org]() [site.jrebirth.org]() [sites.jrebirth.org]()

