## Observer Design Pattern Activity

In this assignment, you have access to the interfaces Subject.java and Observer.java, which specify the contract for defining Subject-Observer relationships in this project.

The WeatherStation class is the "concrete subject". Your first task is to implement all of the functions specified by "TODO" comments:
- attach an observer
- detach an observer
- notify all the observers attached of the current state
- update the current state (properties) and then use notifyObservers to broadcast that to all observer objects

When these are implemented, you should be able to notice a difference in your code output.

Then, create a new concrete observer, "WebDisplay.java". This should also "observe" a WeatherStation object and tracks and prints its temperature, humidity, and pressure properties.

After implementing WebDisplay.java, modify Driver.java to create a new WebDisplay object and attach it to the WeatherStation object.

Checklist of completion:

All "TODO" comments in WeatherStation.java, WebDisplay.java, and Driver.java are addressed. The Driver code should print changes happening from all observer objects.