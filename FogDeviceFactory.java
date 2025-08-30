//Define the contents of FogDeviceFactory.java
fog_device_factory_code = "";
package org.fog.utils;

import org.fog.entities.FogDevice;
import java.util.*;

public class FogDeviceFactory {

    public static List<FogDevice> createFogDevices() {
        List<FogDevice> devices = new ArrayList<>();

        devices.add(new FogDevice("Fog-1", 1000, 1000, 10000, 10000, 3.0, 100, 0.1));
        devices.add(new FogDevice("Fog-2", 1200, 800, 8000, 8000, 2.5, 90, 0.2));
        devices.add(new FogDevice("Fog-3", 900, 900, 9000, 9000, 3.2, 95, 0.3));
        devices.add(new FogDevice("Fog-4", 1100, 1100, 11000, 11000, 2.8, 85, 0.4));
        devices.add(new FogDevice("Fog-5", 950, 1050, 9500, 9500, 3.1, 80, 0.2));
        devices.add(new FogDevice("Fog-6", 1050, 1000, 10000, 10000, 3.0, 90, 0.25));

        return devices;
    }
}

