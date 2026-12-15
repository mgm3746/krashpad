/**********************************************************************************************************************
 * krashpad                                                                                                           *
 *                                                                                                                    *
 * Copyright (c) 2020-2026 Mike Millson                                                                               *
 *                                                                                                                    * 
 * This program and the accompanying materials are made available under the terms of the Eclipse Public License       * 
 * v. 2.0 which is available at https://www.eclipse.org/legal/epl-2.0, or the Apache License, Version 2.0 which is    *
 * available at https://www.apache.org/licenses/LICENSE-2.0.                                                          *
 *                                                                                                                    *
 * SPDX-License-Identifier: EPL-2.0 OR Apache-2.0                                                                     *
 *                                                                                                                    *
 * Contributors:                                                                                                      *
 *    Mike Millson - initial API and implementation                                                                   *
 *********************************************************************************************************************/
package org.github.krashpad.util.jdk;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * @author <a href="mailto:mmillson@redhat.com">Mike Millson</a>
 * 
 */
class TestJdkRegEx {

    @Test
    void testAddress32Bit() {
        String release = "0x08ec6400";
        assertTrue(release.matches(JdkRegEx.ADDRESS32), "Address not identified.");
    }

    @Test
    void testAddress64Bit() {
        String release = "0x000000000232c800";
        assertTrue(release.matches(JdkRegEx.ADDRESS64), "Address not identified.");
    }

    @Test
    void testAmqRun() {
        String javaCommand = "java_command: org.apache.activemq.artemis.boot.Artemis run";
        assertTrue(javaCommand.matches(JdkRegEx.ARTEMIS_COMMAND), "AMQ not recognized.");
        assertFalse(javaCommand.matches(JdkRegEx.COMMAND_ARTEMIS_CLI), "AMQ CLI incorrectly recognized.");
    }

    @Test
    void testAmqStart() {
        String javaCommand = "java_command: org.apache.activemq.artemis.boot.Artemis start";
        assertTrue(javaCommand.matches(JdkRegEx.ARTEMIS_COMMAND), "AMQ not recognized.");
        assertFalse(javaCommand.matches(JdkRegEx.COMMAND_ARTEMIS_CLI), "AMQ CLI incorrectly recognized.");
    }

    @Test
    void testAppDynamicsJar() {
        String jar = "javaagent.jar";
        assertTrue(jar.matches(JdkRegEx.JAR_APP_DYNAMICS), "AppDynamics jar not identified.");
    }

    @Test
    void testAppDynamicsJavaAgentLinux() {
        String javaagent = "-javaagent:/path/to/appdynamics/javaagent.jar";
        assertTrue(javaagent.matches(JdkRegEx.JAVAAGENT_APP_DYNAMICS), "AppDynamics javaagent not identified.");
    }

    @Test
    void testAppDynamicsJavaAgentWindows() {
        String javaagent = "-javaagent:C:\\appdynamics\\appagent\\javaagent\\javaagent.jar";
        assertTrue(javaagent.matches(JdkRegEx.JAVAAGENT_APP_DYNAMICS), "AppDynamics javaagent not identified.");
    }

    @Test
    void testAppDynamicsPackage() {
        String pckage = "com.singularity.ee.agent";
        assertTrue(pckage.matches(JdkRegEx.PACKAGE_APP_DYNAMICS), "AppDynamics package not identified.");
    }

    @Test
    void testBlankLine() {
        String logLine = "";
        assertTrue(logLine.matches(JdkRegEx.BLANK_LINE), "Blank line not identified.");
    }

    @Test
    void testBuildDateTime21() {
        String buildDateTime = "2023-08-27T04:16:29Z";
        assertTrue(buildDateTime.matches(JdkRegEx.BUILD_DATETIME_21), "Build date/time JDK21 not recognized.");
    }

    @Test
    void testBuildStringJdk20() {
        String release = "20.0.1+9";
        assertTrue(release.matches(JdkRegEx.BUILD_STRING), "Build string not identified.");
    }

    @Test
    void testBuildStringJdk21Long() {
        String release = "21.0.1+12-LTS";
        assertTrue(release.matches(JdkRegEx.BUILD_STRING), "Build string not identified.");
    }

    @Test
    void testBuildStringJdk21Short() {
        String release = "21+35-LTS";
        assertTrue(release.matches(JdkRegEx.BUILD_STRING), "Build string not identified.");
    }

    @Test
    void testBuildStringJdk8() {
        String release = "1.8.0_251-b08";
        assertTrue(release.matches(JdkRegEx.BUILD_STRING), "Build string not identified.");
    }

    @Test
    void testClass() {
        String address = "com.example.MyClass";
        assertTrue(address.matches(JdkRegEx.CLASS), "CLASS not recognized.");
    }

    @Test
    void testClassInner() {
        String address = "com.example.MyClass$MyInnerClass";
        assertTrue(address.matches(JdkRegEx.CLASS), "CLASS not recognized.");
    }

    @Test
    void testClassStartsWithNumber() {
        String address = "com.example.1MyClass";
        assertFalse(address.matches(JdkRegEx.CLASS), "CLASS incorrectly recognized.");
    }

    @Test
    void testClassStartsWithUnderscore() {
        String address = "com.example._MyClass";
        assertTrue(address.matches(JdkRegEx.CLASS), "CLASS not recognized.");
    }

    @Test
    void testClassWithSpaceAtEnd() {
        String address = "java.util.HashMap$KeyIterator ";
        assertTrue(address.matches(JdkRegEx.CLASS), "CLASS not recognized.");
    }

    @Test
    void testCommandEapCli() {
        String javaCommand = "java_command: E:\\path\\to\\jboss-eap\\jboss-modules.jar -mp "
                + "E:\\path\\to\\jboss-eap\\modules org.jboss.as.cli --connect --command=ls "
                + "profile=path/subsystem=datasources/data-source";
        assertTrue(javaCommand.matches(JdkRegEx.COMMAND_EAP_CLI), "Command not recognized.");
    }

    @Test
    void testCommandJeusDomainAdminServerBootstrapper() {
        String javaCommand = "java_command: jeus.server.admin.DomainAdminServerBootstrapper -u myuser -p mypass "
                + "-domain mydomain -server myserver -verbose -domain mydomain -server myserver";
        assertTrue(javaCommand.matches(JdkRegEx.COMMAND_JEUS), "Command not recognized.");
    }

    @Test
    void testCommandJeusServerBootstrapper() {
        String javaCommand = "java_command: jeus.server.ServerBootstrapper -domain mydomain -u myuser -server myserver";
        assertTrue(javaCommand.matches(JdkRegEx.COMMAND_JEUS), "JBoss version check not recognized.");
    }

    @Test
    void testCrashDate() {
        String time = "Tue Aug 18 14:10:59 2020";
        assertTrue(time.matches(JdkRegEx.CRASH_DATE_TIME), "'" + time + "' is a valid crash time.");
    }

    @Test
    void testCrashDatewithTimeZone() {
        String time = "Tue Mar  1 09:13:16 2022 UTC";
        assertTrue(time.matches(JdkRegEx.CRASH_DATE_TIME), "'" + time + "' is a valid crash time.");
    }

    @Test
    void testDeviceIds() {
        String s = "fd:0d";
        assertTrue(s.matches(JdkRegEx.DEVICE_IDS), "Device ids not identified.");
    }

    @Test
    void testDirectoryRhel8Amd64RpmOpenjdk17u8() {
        String dir = "java-17-openjdk-17.0.8.0.7-2.el8.x86_64";
        assertTrue(dir.matches(JdkRegEx.RH_RPM_OPENJDK17_DIR), "Red Hat RPM directory not identified.");
    }

    @Test
    void testDirectoryRhel8Amd64RpmOpenjdk21u12Dash1() {
        String dir = "java-21-openjdk-21.0.12.0.8-1.1.el8.x86_64";
        assertTrue(dir.matches(JdkRegEx.RH_RPM_OPENJDK21_DIR), "Red Hat RPM directory not identified.");
    }

    @Test
    void testDirectoryRhel8Dot2Amd64RpmOpenjdk11() {
        String dir = "java-11-openjdk-11.0.8.10-0.el8_2.x86_64";
        assertTrue(dir.matches(JdkRegEx.RH_RPM_OPENJDK11_DIR), "Red Hat RPM OpenJDK directory not identified.");
    }

    @Test
    void testDirectoryRhel8Jdk17November2026Update() {
        String dir = "java-17-openjdk-17.0.21.1.2-2.1.el8.x86_64";
        assertTrue(dir.matches(JdkRegEx.RH_RPM_OPENJDK17_DIR), "Red Hat RPM directory not identified.");
    }

    @Test
    void testDynatraceDtagent() {
        String address = "dtagent.dll";
        assertTrue(address.matches(JdkRegEx.NATIVE_LIBRARY_DYNATRACE), "NATIVE_LIBRARY_DYNATRACE not recognized.");
    }
    @Test
    void testDynatraceDtagentcore() {
        String address = "dtagentcore.dll";
        assertTrue(address.matches(JdkRegEx.NATIVE_LIBRARY_DYNATRACE), "NATIVE_LIBRARY_DYNATRACE not recognized.");
    }

    @Test
    void testFileOffset() {
        String s = "0001a000";
        assertTrue(s.matches(JdkRegEx.FILE_OFFSET), "File offset not identified.");
    }

    @Test
    void testFileOffset9() {
        String s = "1011c7000";
        assertTrue(s.matches(JdkRegEx.FILE_OFFSET), "File offset not identified.");
    }

    @Test
    void testInode() {
        String s = "135188646";
        assertTrue(s.matches(JdkRegEx.INODE), "Inode not identified.");
    }

    @Test
    void testJavaThreadJeus() {
        String thread = "  0x00007ff434057000 JavaThread \"jeus.server.Server\" [_thread_blocked, id=2663909, "
                + "stack(0x00007ff43b657000,0x00007ff43b757000)]";
        assertTrue(thread.matches(JdkRegEx.THREAD_JEUS), "JEUS thread not identified.");
    }

    @Test
    void testJBossVersionDoubleDashVersion() {
        String javaCommand = "java_command: C:\\path\\to\\jboss-modules.jar -mp "
                + "C:\\path\\to\\modules org.jboss.as.standalone -Djboss.home.dir=C:\\path\\to --version";
        assertTrue(javaCommand.matches(JdkRegEx.COMMAND_JBOSS_VERSION), "JBoss version check not recognized.");
    }

    @Test
    void testJBossVersionLowercaseV() {
        String javaCommand = "java_command: C:\\path\\to\\jboss-modules.jar -mp "
                + "C:\\path\\to\\modules org.jboss.as.standalone -Djboss.home.dir=C:\\path\\to -v";
        assertTrue(javaCommand.matches(JdkRegEx.COMMAND_JBOSS_VERSION), "JBoss version check not recognized.");
    }

    @Test
    void testJBossVersionSingleDashVersion() {
        String javaCommand = "java_command: C:\\path\\to\\jboss-modules.jar -mp "
                + "C:\\path\\to\\modules org.jboss.as.standalone -Djboss.home.dir=C:\\path\\to -version";
        assertTrue(javaCommand.matches(JdkRegEx.COMMAND_JBOSS_VERSION), "JBoss version check not recognized.");
    }

    @Test
    void testJBossVersionUppercaseV() {
        String javaCommand = "java_command: C:\\path\\to\\jboss-modules.jar -mp "
                + "C:\\path\\to\\modules org.jboss.as.standalone -Djboss.home.dir=C:\\path\\to -V";
        assertTrue(javaCommand.matches(JdkRegEx.COMMAND_JBOSS_VERSION), "JBoss version check not recognized.");
    }

    @Test
    void testMemoryRegionLinux() {
        String s = "7f0f159f8000-7f0f159f9000";
        assertTrue(s.matches(JdkRegEx.MEMORY_REGION), "Memory region not identified.");
    }

    @Test
    void testMemoryRegionWindows() {
        String s = "0x0000000052380000 - 0x0000000052bda000";
        assertTrue(s.matches(JdkRegEx.MEMORY_REGION), "Memory region not identified.");
    }

    @Test
    void testNativeLibrary() {
        assertTrue("jvm.so".matches(JdkRegEx.NATIVE_LIBRARY), "jvm.so not identified as native library.");
        assertTrue("my_app.so".matches(JdkRegEx.NATIVE_LIBRARY), "my_app.so not identified as native library.");
        assertTrue("my.app.so".matches(JdkRegEx.NATIVE_LIBRARY), "my.app.so not identified as native library.");
        assertTrue("my-app.so".matches(JdkRegEx.NATIVE_LIBRARY), "my-app.so not identified as native library.");
        assertTrue("my-app.so.1".matches(JdkRegEx.NATIVE_LIBRARY), "my-app.so.1 not identified as native library.");
        assertTrue("my-app.so.1.2.3".matches(JdkRegEx.NATIVE_LIBRARY),
                "my-app.so.1.2.3 not identified as native library.");
        assertTrue("jvm.dll".matches(JdkRegEx.NATIVE_LIBRARY), "jvm.dll not identified as native library.");
        assertTrue("my44.dll".matches(JdkRegEx.NATIVE_LIBRARY), "my44.dll not identified as native library.");
        assertTrue("PSAPI.DLL".matches(JdkRegEx.NATIVE_LIBRARY), "PSAPI.DLL not identified as native library.");
        assertFalse("app.jar".matches(JdkRegEx.NATIVE_LIBRARY), "app.jar incorreclty identified as native library.");
        assertFalse("app.dll.jar".matches(JdkRegEx.NATIVE_LIBRARY),
                "app.jar incorreclty identified as native library.");
    }

    @Test
    void testNativeLibraryDynatrace() {
        assertTrue("liboneagentjava.so".matches(JdkRegEx.NATIVE_LIBRARY),
                "liboneagentjava.so not identified as Dynatrace native library.");
        assertTrue("liboneagentloader.so".matches(JdkRegEx.NATIVE_LIBRARY),
                "liboneagentloader.so not identified as Dynatrace native library.");
        assertTrue("liboneagentproc.so".matches(JdkRegEx.NATIVE_LIBRARY),
                "liboneagentproc.so not identified as Dynatrace native library.");
    }

    @Test
    void testOracleJdbcOciDriverLinux() {
        String release = "libocijdbc11.so";
        assertTrue(release.matches(JdkRegEx.ORACLE_JDBC_OCI_DRIVER), "Oracle JDBC OCI driver not identified.");
    }

    @Test
    void testOracleJdbcOciDriverPathLinux() {
        String release = "/ora01/app/oracle/product/11.2.0/client_1/lib/libocijdbc11.so";
        assertTrue(release.matches(JdkRegEx.ORACLE_JDBC_OCI_DRIVER_PATH),
                "Oracle JDBC OCI driver path not identified.");
    }

    @Test
    void testOracleJdbcOciDriverWindows() {
        String release = "libocijdbc11.dll";
        assertTrue(release.matches(JdkRegEx.ORACLE_JDBC_OCI_DRIVER), "Oracle JDBC OCI driver not identified.");
    }

    @Test
    void testPercent() {
        String address = "54%";
        assertTrue(address.matches(JdkRegEx.PERCENT), "PERCENT not recognized.");
    }

    @Test
    void testPermission() {
        String s = "rw-p";
        assertTrue(s.matches(JdkRegEx.PERMISION), "Permission not identified.");
    }

    @Test
    void testPointerInvalid32Bit() {
        String address = "0xffffffff";
        assertTrue(address.matches(JdkRegEx.POINTER_INVALID), "Invalid pointer not recognized.");
    }

    @Test
    void testPointerInvalid64Bit() {
        String address = "0xffffffffffffffff";
        assertTrue(address.matches(JdkRegEx.POINTER_INVALID), "Invalid pointer not recognized.");
    }

    @Test
    void testPointerNull32Bit() {
        String address = "0x00000000";
        assertTrue(address.matches(JdkRegEx.POINTER_NULL), "Null pointer not recognized.");
    }

    @Test
    void testPointerNull64Bit() {
        String address = "0x0000000000000000";
        assertTrue(address.matches(JdkRegEx.POINTER_NULL), "Null pointer not recognized.");
    }

    @Test
    void testPostgresqlJdbcDriver() {
        String release = "postgresql-42.2.5.jar";
        assertTrue(release.matches(JdkRegEx.POSTGRESQL_JDBC_DRIVER), "PostgreSQL JDBC driver not identified.");
    }

    @Test
    void testPostgresqlJdbcDriverPathLinux() {
        String release = "/opt/jboss/modules/system/layers/base/org/postgresql/main/postgresql-42.2.5.jar";
        assertTrue(release.matches(JdkRegEx.POSTGRESQL_JDBC_DRIVER_PATH), "PostreSQL JDBC driver path not identified.");
    }

    @Test
    void testRegionAio() {
        String s = "[aio]";
        assertTrue(s.matches(JdkRegEx.AREA), "Area not identified.");
    }

    @Test
    void testRegionHeap() {
        String s = "[heap]";
        assertTrue(s.matches(JdkRegEx.AREA), "Area not identified.");
    }

    @Test
    void testRegionVsyscall() {
        String s = "[vsyscall]";
        assertTrue(s.matches(JdkRegEx.AREA), "Area not identified.");
    }

    @Test
    void testRegionVvar() {
        String s = "[vvar]";
        assertTrue(s.matches(JdkRegEx.AREA), "Area not identified.");
    }

    @Test
    void testReleaseStringJdk12() {
        String release = "12.0.1+12";
        assertTrue(release.matches(JdkRegEx.VERSION_STRING), "Version string not identified.");
    }

    @Test
    void testRhel6Amd64RpmOpenjdk8Dir() {
        String dir = "java-1.8.0-openjdk-1.8.0.262.b10-0.el6_10.x86_64";
        assertTrue(dir.matches(JdkRegEx.RH_RPM_OPENJDK8_DIR), "Red Hat RPM OpenJDK directory not identified.");
    }

    @Test
    void testRhel6Amd64RpmOpenjdk8LibjvmFilePath() {
        String javaHome = "/usr/lib/jvm/java-1.8.0-openjdk-1.8.0.262.b10-0.el6_10.x86_64";
        assertTrue(javaHome.matches(JdkRegEx.RH_RPM_OPENJDK8_JAVA_HOME), "Red Hat RPM file path not identified.");
    }

    @Test
    void testRhel7Amd64RpmOpenjdk11Dir() {
        String dir = "java-11-openjdk-11.0.7.10-4.el7_8.x86_64";
        assertTrue(dir.matches(JdkRegEx.RH_RPM_OPENJDK11_DIR), "Red Hat RPM OpenJDK directory not identified.");
    }

    @Test
    void testRhel7Amd64RpmOpenjdk11LibjvmFilePath() {
        String javaHome = "/usr/lib/jvm/java-11-openjdk-11.0.7.10-4.el7_8.x86_64";
        assertTrue(javaHome.matches(JdkRegEx.RH_RPM_OPENJDK11_JAVA_HOME), "Red Hat RPM file path not identified.");
    }

    @Test
    void testRhel7Amd64RpmOpenjdk8Dir() {
        String dir = "java-1.8.0-openjdk-1.8.0.131-11.b12.el7.x86_64";
        assertTrue(dir.matches(JdkRegEx.RH_RPM_OPENJDK8_DIR), "Red Hat RPM OpenJDK directory not identified.");
    }

    @Test
    void testRhel7Amd64RpmOpenjdk8LibjvmFilePath() {
        String javaHome = "/usr/lib/jvm/java-1.8.0-openjdk-1.8.0.131-11.b12.el7.x86_64";
        assertTrue(javaHome.matches(JdkRegEx.RH_RPM_OPENJDK8_JAVA_HOME), "Red Hat RPM file path not identified.");
    }

    @Test
    void testRhel7Amd64RpmOpenjdk8u342Dir() {
        String dir = "java-1.8.0-openjdk-1.8.0.342.b07-1.el7_9.x86_64";
        assertTrue(dir.matches(JdkRegEx.RH_RPM_OPENJDK8_DIR), "Red Hat RPM OpenJDK directory not identified.");
    }

    @Test
    void testRhel7Ppc64leRpmOpenjdk8Dir() {
        String dir = "java-1.8.0-openjdk-1.8.0.265.b01-1.el7_9.ppc64le";
        assertTrue(dir.matches(JdkRegEx.RH_RPM_OPENJDK8_DIR), "Red Hat RPM OpenJDK directory not identified.");
    }

    @Test
    void testRhel7Ppc64leRpmOpenjdk8LibjvmFilePath() {
        String javaHome = "/usr/lib/jvm/java-1.8.0-openjdk-1.8.0.265.b01-1.el7_9.ppc64le";
        assertTrue(javaHome.matches(JdkRegEx.RH_RPM_OPENJDK8_JAVA_HOME), "Red Hat RPM file path not identified.");
    }

    @Test
    void testRhel7Ppc64RpmOpenjdk8Dir() {
        String dir = "java-1.8.0-openjdk-1.8.0.282.b08-1.el7_9.ppc64";
        assertTrue(dir.matches(JdkRegEx.RH_RPM_OPENJDK8_DIR), "Red Hat RPM OpenJDK directory not identified.");
    }
    
    @Test
    void testRhel8Amd64RpmOpenjdk11Dir() {
        String dir = "java-11-openjdk-11.0.10.0.9-8.el8.x86_64";
        assertTrue(dir.matches(JdkRegEx.RH_RPM_OPENJDK11_DIR), "Red Hat RPM OpenJDK directory not identified.");
    }

    @Test
    void testRhel8Amd64RpmOpenjdk11Dir4PointRelease() {
        String dir = "java-11-openjdk-11.0.10.0.9-0.el7_9.x86_64";
        assertTrue(dir.matches(JdkRegEx.RH_RPM_OPENJDK11_DIR), "Red Hat RPM OpenJDK directory not identified.");
    }

    @Test
    void testRhel8Amd64RpmOpenjdk11LibjvmFilePath() {
        String javaHome = "/usr/lib/jvm/java-11-openjdk-11.0.8.10-0.el8_2.x86_64";
        assertTrue(javaHome.matches(JdkRegEx.RH_RPM_OPENJDK11_JAVA_HOME), "Red Hat RPM file path not identified.");
    }

    @Test
    void testRhel8Amd64RpmOpenjdk21u12Dash1LibjvmFilePath() {
        String javaHome = "/usr/lib/jvm/java-21-openjdk-21.0.12.0.8-1.1.el8.x86_64";
        assertTrue(javaHome.matches(JdkRegEx.RH_RPM_OPENJDK21_JAVA_HOME), "Red Hat RPM file path not identified.");
    }

    @Test
    void testRhel9Amd64RpmOpenjdk11LibjvmFilePath() {
        String javaHome = "/usr/lib/jvm/java-11-openjdk-11.0.17.0.8-2.el9_0.x86_64";
        assertTrue(javaHome.matches(JdkRegEx.RH_RPM_OPENJDK11_JAVA_HOME), "Red Hat RPM file path not identified.");
    }

    @Test
    void testRhel9Amd64RpmOpenjdk17LibjvmFilePath() {
        String javaHome = "/usr/lib/jvm/java-17-openjdk-17.0.5.0.8-2.el9_0.x86_64";
        assertTrue(javaHome.matches(JdkRegEx.RH_RPM_OPENJDK17_JAVA_HOME), "Red Hat RPM file path not identified.");
    } 

    @Test
    void testSize2Kb() {
        String address = "3.00 KB";
        assertTrue(address.matches(JdkRegEx.SIZE2), "SIZE2 not recognized.");
    }

    @Test
    void testSize2Mb() {
        String address = "395.36 MB";
        assertTrue(address.matches(JdkRegEx.SIZE2), "SIZE2 not recognized.");
    }

    @Test
    void testSizeGb() {
        String address = "1.00 GB";
        assertTrue(address.matches(JdkRegEx.SIZE2), "SIZE2 not recognized.");
    }

    @Test
    void testSizeK() {
        String size = "1234k";
        assertTrue(size.matches(JdkRegEx.SIZE), "Size not recognized.");
    }

    @Test
    void testSizeMbWholeNumber() {
        String address = "4710400M";
        assertTrue(address.matches(JdkRegEx.SIZE), "SIZE not recognized.");
    }

    @Test
    void testTimestampDecimalComma() {
        String timestamp = "1,123";
        assertTrue(timestamp.matches(JdkRegEx.TIMESTAMP), "'" + timestamp + "' is a valid timestamp.");
    }

    @Test
    void testTimestampLessThanOne() {
        String timestamp = ".123";
        assertTrue(timestamp.matches(JdkRegEx.TIMESTAMP), "Timestamps less than one do not have a leading zero.");
    }

    @Test
    void testTimestampValid() {
        String timestamp = "1.123";
        assertTrue(timestamp.matches(JdkRegEx.TIMESTAMP), "'" + timestamp + "' is a valid timestamp.");
    }

    @Test
    void testTimestampWithCharacter() {
        String timestamp = "A.123";
        assertFalse(timestamp.matches(JdkRegEx.TIMESTAMP), "Timestamps are decimal numbers.");
    }

    @Test
    void testTimestampWithFewerDecimalPlaces() {
        String timestamp = "1.12";
        assertFalse(timestamp.matches(JdkRegEx.TIMESTAMP), "Timestamps have 3 decimal places.");
    }

    @Test
    void testTimestampWithMoreDecimalPlaces() {
        String timestamp = "1.1234";
        assertFalse(timestamp.matches(JdkRegEx.TIMESTAMP), "Timestamps have 3 decimal places.");
    }

    @Test
    void testTimestampWithNoDecimal() {
        String timestamp = "11234";
        assertFalse(timestamp.matches(JdkRegEx.TIMESTAMP), "Timestamps have 3 decimal places.");
    }

    @Test
    void testTomcatNativeConnectorLinux() {
        String address = "libtcnative-1.so.0.2.30";
        assertTrue(address.matches(JdkRegEx.NATIVE_LIBRARY_TOMCAT_CONNECTOR),
                "NATIVE_LIBRARY_TOMCAT_CONNECTOR not recognized.");
    }

    @Test
    void testTomcatNativeConnectorWindows() {
        String address = "libtcnative-1.dll";
        assertTrue(address.matches(JdkRegEx.NATIVE_LIBRARY_TOMCAT_CONNECTOR),
                "NATIVE_LIBRARY_TOMCAT_CONNECTOR not recognized.");
    }

    @Test
    void testZ() {
        String heap = " ZHeap           used 3999154M, capacity 4710400M, max capacity 4710400M";
        assertTrue(heap.matches(JdkRegEx.Z), "Z heap data not recognized.");
    }
}
