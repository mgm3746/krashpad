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
package org.github.krashpad.domain.jdk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.github.joa.domain.Arch;
import org.github.joa.domain.Os;
import org.github.krashpad.domain.LogEvent;
import org.github.krashpad.util.Constants.OsVendor;
import org.github.krashpad.util.Constants.OsVersion;
import org.github.krashpad.util.jdk.JdkUtil;
import org.junit.jupiter.api.Test;

/**
 * @author <a href="mailto:mmillson@redhat.com">Mike Millson</a>
 * 
 */
class TestUname {

    @Test
    void testFedora44() {
        String logLine = "uname: Linux 7.1.8-200.fc44.x86_64 #1 SMP PREEMPT_DYNAMIC Mon Aug 10 03:35:23 UTC 2026 "
                + "x86_64";
        assertTrue(JdkUtil.identifyEventType(logLine, null) == JdkUtil.LogEventType.UNAME,
                JdkUtil.LogEventType.UNAME.toString() + " not identified.");
        LogEvent event = JdkUtil.parseLogLine(logLine, null);
        assertEquals(Arch.X86_64, ((Uname) event).getArch(), "Arch not correct.");
        assertEquals(Os.LINUX, ((Uname) event).getOsType(), "Version not correct.");
        assertEquals(7, ((Uname) event).getKernelVersionMajor(), "Kernel major version not correct.");
        assertEquals(1, ((Uname) event).getKernelVersionMinor(), "Kernel minor version not correct.");
        assertEquals(OsVendor.FEDORA, ((Uname) event).getOsVendor(), "Vendor not correct.");
        assertEquals(OsVersion.FEDORA44, ((Uname) event).getOsVersion(), "Version not correct.");
    }

    @Test
    void testI686Pc() {
        String logLine = "uname:SunOS 5.11 11.3 i86pc  (T2 libthread)";
        assertTrue(JdkUtil.identifyEventType(logLine, null) == JdkUtil.LogEventType.UNAME,
                JdkUtil.LogEventType.UNAME.toString() + " not identified.");
        LogEvent event = JdkUtil.parseLogLine(logLine, null);
        assertEquals(Arch.I86PC, ((Uname) event).getArch(), "Arch not correct.");
        assertEquals(Os.SOLARIS, ((Uname) event).getOsType(), "Version not correct.");
        assertEquals("SunOS 5.11 11.3 i86pc", ((Uname) event).getKernelString(), "Kernel string not correct.");
        assertEquals(5, ((Uname) event).getKernelVersionMajor(), "Kernel major version not correct.");
        assertEquals(11, ((Uname) event).getKernelVersionMinor(), "Kernel minor version not correct.");
        assertEquals(OsVendor.ORACLE, ((Uname) event).getOsVendor(), "Vendor not correct.");
    }

    @Test
    void testIdentity() {
        String logLine = "uname:Linux 3.10.0-1127.19.1.el7.x86_64 #1 SMP Tue Aug 11 19:12:04 EDT 2020 x86_64";
        assertTrue(JdkUtil.identifyEventType(logLine, null) == JdkUtil.LogEventType.UNAME,
                JdkUtil.LogEventType.UNAME.toString() + " not identified.");
    }

    @Test
    void testParseLogLine() {
        String logLine = "uname:Linux 3.10.0-1127.19.1.el7.x86_64 #1 SMP Tue Aug 11 19:12:04 EDT 2020 x86_64";
        assertTrue(JdkUtil.parseLogLine(logLine, null) instanceof Uname,
                JdkUtil.LogEventType.OS_INFO.toString() + " not parsed.");
    }

    @Test
    void testRhel10Update2() {
        String logLine = "uname: Linux 6.12.0-211.16.1.el10_2.x86_64 #1 SMP PREEMPT_DYNAMIC "
                + "Mon May 18 10:23:57 EDT 2026 x86_64";
        assertTrue(JdkUtil.identifyEventType(logLine, null) == JdkUtil.LogEventType.UNAME,
                JdkUtil.LogEventType.UNAME.toString() + " not identified.");
        LogEvent event = JdkUtil.parseLogLine(logLine, null);
        assertEquals(Arch.X86_64, ((Uname) event).getArch(), "Arch not correct.");
        assertEquals(Os.LINUX, ((Uname) event).getOsType(), "Version not correct.");
        assertEquals("Linux 6.12.0-211.16.1.el10_2.x86_64", ((Uname) event).getKernelString(),
                "Kernel string not correct.");
        assertEquals(6, ((Uname) event).getKernelVersionMajor(), "Kernel major version not correct.");
        assertEquals(12, ((Uname) event).getKernelVersionMinor(), "Kernel minor version not correct.");
        assertEquals(OsVendor.REDHAT, ((Uname) event).getOsVendor(), "Vendor not correct.");
        assertEquals(OsVersion.RHEL10, ((Uname) event).getOsVersion(), "Version not correct.");
    }

    @Test
    void testRhel7() {
        String logLine = "uname:Linux 3.10.0-1127.19.1.el7.x86_64 #1 SMP Tue Aug 11 19:12:04 EDT 2020 x86_64";
        assertTrue(JdkUtil.identifyEventType(logLine, null) == JdkUtil.LogEventType.UNAME,
                JdkUtil.LogEventType.UNAME.toString() + " not identified.");
        LogEvent event = JdkUtil.parseLogLine(logLine, null);
        assertEquals(Arch.X86_64, ((Uname) event).getArch(), "Arch not correct.");
        assertEquals(Os.LINUX, ((Uname) event).getOsType(), "Version not correct.");
        assertEquals(3, ((Uname) event).getKernelVersionMajor(), "Kernel major version not correct.");
        assertEquals(10, ((Uname) event).getKernelVersionMinor(), "Kernel minor version not correct.");
        assertEquals(OsVendor.REDHAT, ((Uname) event).getOsVendor(), "Vendor not correct.");
        assertEquals(OsVersion.RHEL7, ((Uname) event).getOsVersion(), "Version not correct.");
    }

    @Test
    void testRhel7Ppc64() {
        String logLine = "uname:Linux 3.10.0-693.el7.ppc64 #1 SMP Thu Jul 6 20:01:28 EDT 2017 ppc64";
        assertTrue(JdkUtil.identifyEventType(logLine, null) == JdkUtil.LogEventType.UNAME,
                JdkUtil.LogEventType.UNAME.toString() + " not identified.");
        LogEvent event = JdkUtil.parseLogLine(logLine, null);
        assertEquals(Arch.PPC64, ((Uname) event).getArch(), "Arch not correct.");
        assertEquals(Os.LINUX, ((Uname) event).getOsType(), "Version not correct.");
        assertEquals(OsVendor.REDHAT, ((Uname) event).getOsVendor(), "Vendor not correct.");
        assertEquals(OsVersion.RHEL7, ((Uname) event).getOsVersion(), "Version not correct.");
    }

    @Test
    void testRhel7Ppc64le() {
        String logLine = "uname:Linux 3.10.0-862.9.1.el7.ppc64le #1 SMP Wed Jun 27 08:33:42 UTC 2018 ppc64le";
        assertTrue(JdkUtil.identifyEventType(logLine, null) == JdkUtil.LogEventType.UNAME,
                JdkUtil.LogEventType.UNAME.toString() + " not identified.");
        LogEvent event = JdkUtil.parseLogLine(logLine, null);
        assertEquals(Arch.PPC64LE, ((Uname) event).getArch(), "Arch not correct.");
        assertEquals(Os.LINUX, ((Uname) event).getOsType(), "Version not correct.");
        assertEquals(OsVendor.REDHAT, ((Uname) event).getOsVendor(), "Vendor not correct.");
        assertEquals(OsVersion.RHEL7, ((Uname) event).getOsVersion(), "Version not correct.");
    }

    @Test
    void testRhel7Update9() {
        String logLine = "uname:Linux 3.10.0-1160.62.1.rt56.1203.el7.x86_64 #1 SMP PREEMPT RT Thu Mar 24 08:20:30 UTC "
                + "2022 x86_64";
        assertTrue(JdkUtil.identifyEventType(logLine, null) == JdkUtil.LogEventType.UNAME,
                JdkUtil.LogEventType.UNAME.toString() + " not identified.");
        LogEvent event = JdkUtil.parseLogLine(logLine, null);
        assertEquals(Arch.X86_64, ((Uname) event).getArch(), "Arch not correct.");
        assertEquals(Os.LINUX, ((Uname) event).getOsType(), "Version not correct.");
        assertEquals(OsVendor.REDHAT, ((Uname) event).getOsVendor(), "Vendor not correct.");
    }

    @Test
    void testRhel8Update10() {
        String logLine = "uname:Linux 4.18.0-553.179.1.el8_10.x86_64 #1 SMP Sun Oct 25 20:59:55 EDT 2026 x86_64";
        assertTrue(JdkUtil.identifyEventType(logLine, null) == JdkUtil.LogEventType.UNAME,
                JdkUtil.LogEventType.UNAME.toString() + " not identified.");
        LogEvent event = JdkUtil.parseLogLine(logLine, null);
        assertEquals(Arch.X86_64, ((Uname) event).getArch(), "Arch not correct.");
        assertEquals(Os.LINUX, ((Uname) event).getOsType(), "Version not correct.");
        assertEquals("Linux 4.18.0-553.179.1.el8_10.x86_64", ((Uname) event).getKernelString(),
                "Kernel string not correct.");
        assertEquals(4, ((Uname) event).getKernelVersionMajor(), "Kernel major version not correct.");
        assertEquals(18, ((Uname) event).getKernelVersionMinor(), "Kernel minor version not correct.");
        assertEquals(OsVendor.REDHAT, ((Uname) event).getOsVendor(), "Vendor not correct.");
        assertEquals(OsVersion.RHEL8, ((Uname) event).getOsVersion(), "Version not correct.");
    }

    @Test
    void testRhel8Update2() {
        String logLine = "uname:Linux 4.18.0-193.14.3.el8_2.x86_64 #1 SMP Mon Jul 20 15:02:29 UTC 2020 x86_64";
        assertTrue(JdkUtil.identifyEventType(logLine, null) == JdkUtil.LogEventType.UNAME,
                JdkUtil.LogEventType.UNAME.toString() + " not identified.");
        LogEvent event = JdkUtil.parseLogLine(logLine, null);
        assertEquals(Arch.X86_64, ((Uname) event).getArch(), "Arch not correct.");
        assertEquals(Os.LINUX, ((Uname) event).getOsType(), "Version not correct.");
        assertEquals(OsVendor.REDHAT, ((Uname) event).getOsVendor(), "Vendor not correct.");
        assertEquals(OsVersion.RHEL8, ((Uname) event).getOsVersion(), "Version not correct.");
    }

    @Test
    void testRhel8Update5() {
        String logLine = "uname: Linux 4.18.0-348.2.1.el8_5.x86_64 #1 SMP Mon Nov 8 13:30:15 EST 2021 x86_64";
        assertTrue(JdkUtil.identifyEventType(logLine, null) == JdkUtil.LogEventType.UNAME,
                JdkUtil.LogEventType.UNAME.toString() + " not identified.");
        LogEvent event = JdkUtil.parseLogLine(logLine, null);
        assertEquals(Arch.X86_64, ((Uname) event).getArch(), "Arch not correct.");
        assertEquals(Os.LINUX, ((Uname) event).getOsType(), "Version not correct.");
        assertEquals(4, ((Uname) event).getKernelVersionMajor(), "Kernel major version not correct.");
        assertEquals(18, ((Uname) event).getKernelVersionMinor(), "Kernel minor version not correct.");
        assertEquals(OsVendor.REDHAT, ((Uname) event).getOsVendor(), "Vendor not correct.");
    }

    @Test
    void testRhel9Update3Aarch64() {
        String logLine = "uname: Linux 5.14.0-362.18.1.el9_3.aarch64 #1 SMP PREEMPT_DYNAMIC Wed Jan 3 18:51:55 EST "
                + "2024 aarch64";
        assertTrue(JdkUtil.identifyEventType(logLine, null) == JdkUtil.LogEventType.UNAME,
                JdkUtil.LogEventType.UNAME.toString() + " not identified.");
        LogEvent event = JdkUtil.parseLogLine(logLine, null);
        assertEquals(Arch.AARCH64, ((Uname) event).getArch(), "Arch not correct.");
        assertEquals(Os.LINUX, ((Uname) event).getOsType(), "Version not correct.");
        assertEquals(OsVendor.REDHAT, ((Uname) event).getOsVendor(), "Vendor not correct.");
        assertEquals(OsVersion.RHEL9, ((Uname) event).getOsVersion(), "Version not correct.");
    }

    @Test
    void testRhel9Update4S390x() {
        String logLine = "uname: Linux 5.14.0-427.96.1.el9_4.s390x #1 SMP Wed Oct 22 07:02:11 EDT 2025 s390x";
        assertTrue(JdkUtil.identifyEventType(logLine, null) == JdkUtil.LogEventType.UNAME,
                JdkUtil.LogEventType.UNAME.toString() + " not identified.");
        LogEvent event = JdkUtil.parseLogLine(logLine, null);
        assertEquals(Arch.S390X, ((Uname) event).getArch(), "Arch not correct.");
        assertEquals(Os.LINUX, ((Uname) event).getOsType(), "Version not correct.");
        assertEquals(OsVendor.REDHAT, ((Uname) event).getOsVendor(), "Vendor not correct.");
        assertEquals(OsVersion.RHEL9, ((Uname) event).getOsVersion(), "Version not correct.");
    }

    @Test
    void testSolaris() {
        String logLine = "uname:SunOS 5.11 11.4.23.69.3 sun4v";
        assertTrue(JdkUtil.identifyEventType(logLine, null) == JdkUtil.LogEventType.UNAME,
                JdkUtil.LogEventType.UNAME.toString() + " not identified.");
        LogEvent event = JdkUtil.parseLogLine(logLine, null);
        assertEquals(Arch.SPARC, ((Uname) event).getArch(), "Arch not correct.");
        assertEquals(Os.SOLARIS, ((Uname) event).getOsType(), "OS type not correct.");
    }

    @Test
    void testT2Libthread() {
        String logLine = "  (T2 libthread)";
        assertTrue(JdkUtil.identifyEventType(logLine, null) == JdkUtil.LogEventType.UNAME,
                JdkUtil.LogEventType.UNAME.toString() + " not identified.");
    }
}
