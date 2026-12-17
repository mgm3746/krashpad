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

import org.github.krashpad.util.Constants;
import org.github.krashpad.util.KrashUtil;

/**
 * Analysis constants.
 * 
 * @author <a href="mailto:mmillson@redhat.com">Mike Millson</a>
 * 
 */
public enum Analysis {

    /**
     * Property key for a crash in String.compareTo(Object) compiled with the AVX2 instruction set.
     */
    ERROR_AVX2_STRING_COMPARE_TO("error.avx2.string.compare.to"),

    /**
     * Property key for a crash in BufferBlob::flush_icache_stub.
     */
    ERROR_BUFFERBLOB_FLUSH_ICACHE_STUB("error.bufferblob.flush_icache_stub"),

    /**
     * Property key for not being able to get library information.
     */
    ERROR_CANNOT_GET_LIBRARY_INFORMATION("error.cannot.get.library.information"),

    /**
     * Property key for a crash on Intel Xeon Processor (Icelake) on Windows on startup when generating stub routines
     * because the allocated code buffer is too small.
     */
    ERROR_CODE_BUFFER("error.code.buffer"),

    /**
     * Property key for a crash when executing compiled java code.
     */
    ERROR_COMPILED_JAVA_CODE("error.compiled.java.code"),

    /**
     * Property key for a crash in CompilerThread.
     */
    ERROR_COMPILER_THREAD("error.compiler.thread"),

    /**
     * Property key for a crash in C2 CompilerThread at ArrayCopyNode::finish_transform(PhaseGVN*, bool, Node*, Node*)
     * optimizing the standard Java class loader.
     */
    ERROR_COMPILER_THREAD_C2_ARRAYCOPYNODE_FINISHTRANSFORM("error.compiler.thread.c2.arraycopynode.finishtransform"),

    /**
     * Property key for a crash in C2 CompilerThread: "guarantee(n != NULL) failed: No Node."
     */
    ERROR_COMPILER_THREAD_C2_BEAUTIFY_LOOPS("error.compiler.thread.c2.beautify.loops"),

    /**
     * Property key for a crash in C2 CompilerThread: in BoolNode::Ideal(PhaseGVN*, bool).
     */
    ERROR_COMPILER_THREAD_C2_BOOLNODE_IDEAL("error.compiler.thread.c2.boolnode.ideal"),

    /**
     * Property key for a crash in C2 CompilerThread: in IfNode::fold_compares(PhaseIterGVN*)"
     */
    ERROR_COMPILER_THREAD_C2_IFNODE_FOLDCOMPARES("error.compiler.thread.c2.ifnode.foldcompares"),

    /**
     * Property key for a crash in C2 CompilerThread: in MinINode::Ideal(PhaseGVN*, bool).
     */
    ERROR_COMPILER_THREAD_C2_MININODE_IDEAL("error.compiler.thread.c2.mininode.ideal"),

    /**
     * Property key for a crash in PhaseIdealLoop::identical_backtoback_ifs(Node*) compiling Oracle JDBC driver code.
     */
    ERROR_COMPILER_THREAD_C2_PHASEIDEALLOOP_IDE_BAC_IFS("error.compiler.thread.c2.phaseidealloop.ide.bac.ifs"),

    /**
     * Property key for a crash in a Elastic Apm agen.
     */
    ERROR_CRASH_ELASTIC_APM_AGENT("error.crash.elastic.apm.agent"),

    /**
     * Property key for a crash in a 3rd party or unknown library.
     */
    ERROR_CRASH_NATIVE_LIBRARY_UNKNOWN("error.crash.native.library.unknown"),

    /**
     * Property key for a crash due to "java.lang.OutOfMemoryError: GC overhead limit exceeded" in combination with
     * -XX:+CrashOnOutOfMemoryError.
     */
    ERROR_CRASH_ON_OOME_GC_LIMIT("error.crash.on.oome.gc.limit"),

    /**
     * Property key for a crash due to "java.lang.OutOfMemoryError: Java heap space" in combination with
     * -XX:+CrashOnOutOfMemoryError.
     */
    ERROR_CRASH_ON_OOME_HEAP("error.crash.on.oome.heap"),

    /**
     * Property key for a crash due to "java.lang.OutOfMemoryError: Metaspace" in combination with
     * -XX:+CrashOnOutOfMemoryError.
     */
    ERROR_CRASH_ON_OOME_METASPACE("error.crash.on.oome.metaspace"),

    /**
     * Property key for a crash triggered by the tomcat native connector.
     */
    ERROR_CRASH_TOMCAT_NATIVE("error.crash.tomcat.native"),

    /**
     * Property key for a crash due to multiple threads access DirectByteBuffer at the same time.
     */
    ERROR_DIRECT_BYTE_BUFFER_CONTENTION("error.direct.byte.buffer.contention"),

    /**
     * Property key for crash in .NET (dot net) Common Language Runtime (CLR).
     */
    ERROR_DOT_NET_CLR("error.dot.net.clr"),

    /**
     * Property key for crash in Dynatrace code.
     */
    ERROR_DYNATRACE("error.dynatrace"),

    /**
     * Property key for explicit gc disabled running JBoss EAP7.
     */
    ERROR_EXPLICIT_GC_DISABLED_EAP7("error.explicit.gc.disabled.eap7"),

    /**
     * Property key for floating point error.
     */
    ERROR_FPE("error.fpe"),

    /**
     * Property key for a crash due to a temporary font file being removed from java.io.tmpdir.
     */
    ERROR_FREETYPE_FONT_SCALER_GET_GLYPH_IMAGE_NATIVE("error.freetype.font.scaler.get.glyph.image.native"),

    /**
     * Property key for a crash in G1ParScanThreadState::copy_to_survivor_space(InCSetState, oopDesc*, markOopDesc*)
     * fixed in JDK 11.0.10.
     */
    ERROR_G1_PAR_SCAN_THREAD_STATE_COPY_TO_SURVIVOR_SPACE("error.g1_par_scan_thread_state.copy_to_survivor_space"),

    /**
     * Property key for a crash in java.util.GregorianCalendar.computeTime().
     */
    ERROR_GREGORIANCALENDAR_COMPUTETIME("error.gregoriancalendar.computetime"),

    /**
     * Property key for memory identified as corrupted/not working.
     */
    ERROR_HARDWARE_CORRUPTED("error.hardware.corrupted"),

    /**
     * Property key for a crash in java.util.HashMap.
     */
    ERROR_HASHMAP("error.hashmap"),

    /**
     * Property key for an error inspection to of stack.
     */
    ERROR_INSPECTING_TOP_OF_STACK("error.inspecting.top.of.stack"),

    /**
     * Property key for a crash in iText I/O.
     */
    ERROR_ITEXT_IO("error.itext.io"),

    /**
     * Property key for JVM options being passed as command line options (and being ignored).
     */
    ERROR_JAVA_COMMAND_HAS_JVM_OPTIONS("error.java.command.has.jvm.options"),

    /**
     * Property key for system properties being passed as command line options (and being ignored).
     */
    ERROR_JAVA_COMMAND_HAS_SYSTEM_PROPERTIES("error.java.command.has.system.properties"),

    /**
     * Property key for an unknown JDK version.
     */
    ERROR_JDK_VERSION_UNKNOWN("error.jdk.version.unknown"),

    /**
     * Property key for an unsupported JDK version (prior to JDK8).
     */
    ERROR_JDK_VERSION_UNSUPPORTED("error.jdk.version.unsupported"),

    /**
     * Property key for a crash in JDK8 in Deflater when a file is attempting to be modified while Java has it open.
     */
    ERROR_JDK8_DEFLATER_CONTENTION("error.jdk8.deflater.contention"),

    /**
     * Property key for a crash in JDK8 when a JFR class is transformed.
     */
    ERROR_JDK8_JFR_CLASS_TRANSFORMED("error.jdk8.jfr.class.transformed"),

    /**
     * Property key for a crash in JDK8 in libc cfree+0x1c fixed in OpenJDK8 u262.
     * 
     */
    ERROR_JDK8_LIBC_CFREE("error.jdk8.libc.cfree"),

    /**
     * Property key for ShenandoahConcurrentMark::mark_loop_work.
     */
    ERROR_JDK8_SHENANDOAH_MARK_LOOP_WORK("error.jdk8.shenandoah.mark.loop.work"),

    /**
     * Property key for Shenadoah MetadataOnStackMark bug fixed in OpenJDK8 u312.
     */
    ERROR_JDK8_SHENANDOAH_METADATA_ON_STACK_MARK("error.jdk8.shenandoah.metadata.on.stack.mark"),

    /**
     * Property key for ShenadoahRootUpdater bug fixed in OpenJDK8 u282.
     */
    ERROR_JDK8_SHENANDOAH_ROOT_UPDATER("error.jdk8.shenandoah.root.updater"),

    /**
     * Property key for a crash in JDK8 in ZipFile when a file is attempting to be modified while Java has it open.
     */
    ERROR_JDK8_ZIPFILE_CONTENTION("error.jdk8.zipfile.contention"),

    /**
     * Property key for a crash in JFR pd_get_top_frame_for_profiling.
     */
    ERROR_JFR_PD_GET_TOP_FRAME("error.jfr.pd.get.top.frame"),

    /**
     * Property key for a crash in JNA code.
     */
    ERROR_JNA("error.jna"),

    /**
     * Property key for crash in JNA ffi_prep_closure_loc.
     */
    ERROR_JNA_FFI_PREP_CLOSURE_LOC("error.jna.ffi_prep_closure_loc"),

    /**
     * Property key for a crash in JNA code on a Red Hat JDK.
     */
    ERROR_JNA_RH("error.jna.rh"),

    /**
     * Property key for crash in Java Security Services (JSS) code.
     */
    ERROR_JSS("error.jss"),

    /**
     * Property key for a crash in jvm.dll.
     */
    ERROR_JVM_DLL("error.jvm.dll"),

    /**
     * Property key for the JVM configured to use explicit hugepages, but the Linux OS is not.
     */
    ERROR_LARGE_PAGES_HUGETLBFS_EXPLICIT_JVM_YES_OS_NO("error.large.pages.hugetlbfs.explicit.jvm.yes.os.no"),

    /**
     * Property key for the JVM configured to use Transparent Huge Page (THP) large pages for JVM calls using madvise()
     * with the MADV_HUGEPAGE flag, but the Linux kernel is configured to do this for all memory (every 'mmap' of every
     * process) with /sys/kernel/mm/transparent_hugepage/enabled = 'always'.
     */
    ERROR_LARGE_PAGES_THP_JVM_MADVISE_OS_ALWAYS("error.large.pages.thp.jvm.madvise.os.always"),

    /**
     * Property key for the JVM configured to use Transparent Huge Page (THP) large pages for JVM calls using madvise()
     * with the MADV_HUGEPAGE flag, but THPs are disabled in the Linux kernel
     * (/sys/kernel/mm/transparent_hugepage/enabled = 'never').
     */
    ERROR_LARGE_PAGES_THP_JVM_MADVISE_OS_NEVER("error.large.pages.thp.jvm.madvise.os.never"),

    /**
     * Property key for the JVM configured to use large pages with the ZGC collector, but the Linux kernel is not
     * properly configured to provide the large page backing. ZGC uses shmem huge pages for the heap, and none are
     * available (ShmemHugePages = 0).
     */
    ERROR_LARGE_PAGES_ZGC_SHMEM_ZERO("error.large.pages.zgc.shmem.zero"),

    /**
     * Property key for a crash in org.apache.activemq.artemis.nativo.jlibaio.LibaioContext.done() method.
     */
    ERROR_LIBAIO_CONTEXT_DONE("error.libaio.context.done"),

    /**
     * Property key for a crash in libfreeblpriv3.so.
     */
    ERROR_LIBFREEBLPRIV3_SO("error.libfreeblpriv3.so"),

    /**
     * Property key for a crash in libjvm.so.
     */
    ERROR_LIBJVM_SO("error.libjvm.so"),

    /**
     * Property key for LinkageError.
     */
    ERROR_LINKAGE("error.linkage"),

    /**
     * Property key for multiple and/or mixed logging.
     */
    ERROR_LOGGING_MULTIPLE("error.logging.multiple"),

    /**
     * Property key for memory corruption.
     */
    ERROR_MEMORY_CORRUPTION("error.memory.corruption"),

    /**
     * Property key for JVM crash in ModuleEntry::purge_reads.
     */
    ERROR_MODULE_ENTRY_PURGE_READS("error.module.entry.purge.reads"),

    /**
     * Property key for JVM crash in ModuleEntry::purge_reads possible.
     */
    ERROR_MODULE_ENTRY_PURGE_READS_POSSIBLE("error.module.entry.purge.reads.possible"),

    /**
     * Property key for using a multi-thread garbage collector where there are less than 2 cpu/core.
     */
    ERROR_MULTITHREADED_COLLECTOR_LT_2_CPU("error.multithread.collector.lt.2.cpu"),

    /**
     * Property key for generic insufficient physical memory.
     */
    ERROR_OOME("error.oome"),

    /**
     * Property key for the AMQ CLI failing to execute due to insufficient physical memory.
     */
    ERROR_OOME_AMQ_CLI("error.oome.amq.cli"),

    /**
     * Property key for VM crash in CompilerThread in sun.security.ssl.SSLEngineInputRecord::decodeInputRecord compile
     * task due to insufficient physical memory..
     */
    ERROR_OOME_COMPILER_THREAD_C2_SSL_DECODE("error.oome.compiler.thread.c2.ssl.decode"),

    /**
     * Property key for insufficient physical memory due to an external process.
     */
    ERROR_OOME_EXTERNAL("error.oome.external"),

    /**
     * Property key for insufficient physical memory due to an external process or hypervisor ballooning.
     */
    ERROR_OOME_EXTERNAL_OR_HYPERVISOR("error.oome.external.or.hypervisor"),

    /**
     * Property key for the JVM failing to start due to insufficient physical memory when JVM memory &lt; 50% memory.
     */
    ERROR_OOME_EXTERNAL_STARTUP("error.oome.external.startup"),

    /**
     * Property key for insufficient physical memory when doing a JBoss version check (e.g. standalone.sh --version).
     */
    ERROR_OOME_JBOSS_VERSION("error.oome.jboss.version"),

    /**
     * Property key for insufficient physical memory due to the JVM process.
     */
    ERROR_OOME_JVM("error.oome.jvm"),

    /**
     * Property key for the JVM failing to start due to insufficient physical memory.
     */
    ERROR_OOME_JVM_STARTUP("error.oome.jvm.startup"),

    /**
     * Property key for insufficient physical memory due to JVM native memory, an external process, or hypervisor
     * ballooning.
     */
    ERROR_OOME_NATIVE_OR_EXTERNAL("error.oome.native.or.external"),

    /**
     * Property key for generic insufficient physical memory with oops enabled.
     */
    ERROR_OOME_OOPS("error.oome.oops"),

    /**
     * Property key for the JVM failing to allocate memory with strong evidence it is due to vm.overcommit_memory=2, but
     * a resource limit cannot be ruled out.
     */
    ERROR_OOME_OVERCOMMIT_RLIMIT("error.oome.overcommit.rlimit"),

    /**
     * Property key for the JVM failing to start with strong evidence it is due to vm.overcommit_memory=2, but a
     * resource limit cannot be ruled out.
     */
    ERROR_OOME_OVERCOMMIT_RLIMIT_STARTUP("error.oome.overcommit.rlimit.startup"),

    /**
     * Property key for failing to allocate memory due to a resource limit (rlimit).
     */
    ERROR_OOME_RLIMIT("error.oome.rlimit"),

    /**
     * Property key for failing to allocate memory due to max_map_count being reached. .
     */
    ERROR_OOME_RLIMIT_MAX_MAP_COUNT("error.oome.rlimit.max.map.count"),

    /**
     * Property key for failing to allocate memory due to a resource limit (rlimit) being reached or the native heap
     * reaching the java heap base address.
     */
    ERROR_OOME_RLIMIT_OOPS("error.oome.rlimit.oops"),

    /**
     * Property key for the JVM failing to start due to a resource limit (rlimit) being reached or the native heap
     * reaching the java heap base address.
     */
    ERROR_OOME_RLIMIT_OOPS_STARTUP("error.oome.rlimit.oops.startup"),

    /**
     * Property key for the JVM failing to start due to a resource limit (rlimit).
     */
    ERROR_OOME_RLIMIT_STARTUP("error.oome.rlimit.startup"),

    /**
     * Property key for a thread leak causing a limit to be reached.
     */
    ERROR_OOME_THREAD_LEAK("error.oome.thread.leak"),

    /**
     * Property key for a Wildfly or JBoss EAP executor pool leak causing a limit to be reached.
     */
    ERROR_OOME_THREAD_LEAK_EAP_EXECUTOR_POOL("error.oome.thread.leak.eap.executor.pool"),

    /**
     * Property key for "OutOfMemoryError: Compressed class space" caught and thrown.
     */
    ERROR_OOME_THROWN_COMP_CLASS_SPACE("error.oome.thrown.comp.class.space"),

    /**
     * Property key for OutOfMemoryError other than "Metaspace" or "Compressed class space" caught and thrown.
     */
    ERROR_OOME_THROWN_JAVA_HEAP("error.oome.thrown.java.heap"),

    /**
     * Property key for "OutOfMemoryError: Metaspace" caught and thrown.
     */
    ERROR_OOME_THROWN_METASPACE("error.oome.thrown.metaspace"),

    /**
     * Property key for the tomcat shutdown JVM failing to start due to insufficient physical memory.
     */
    ERROR_OOME_TOMCAT_SHUTDOWN("error.oome.tomcat.shutdown"),

    /**
     * Property key for failing to allocate memory due to a windows limit.
     */
    ERROR_OOME_WLIMIT("error.oome.wlimit"),

    /**
     * Property key for failing to allocate memory due to a windows limit being reached or the native heap reaching the
     * java heap base address.
     */
    ERROR_OOME_WLIMIT_OOPS("error.oome.wlimit.oops"),

    /**
     * Property key for a crash due to Windows page file exhaustion.
     */
    ERROR_OOME_WLIMIT_PAGE_FILE("error.oome.wlimit.page.file"),

    /**
     * Property key for the JVM failing to start due to Windows page file exhaustion.
     */
    ERROR_OOME_WLIMIT_PAGE_FILE_STARTUP("error.oome.wlimit.page.file.startup"),

    /**
     * Property key for the JVM failing to start due to hitting some windows memory limit.
     */
    ERROR_OOME_WLIMIT_STARTUP("error.oome.wlimit.startup"),

    /**
     * Property key for incompatible Oracle JDBC driver / JDK versions.
     */
    ERROR_ORACLE_JDBC_JDK_INCOMPATIBLE("error.oracle.jdbc.jdk.incompatible"),

    /**
     * Property key for crash in Oracle JDBC OCI (native) driver code.
     */
    ERROR_ORACLE_JDBC_OCI_DRIVER("error.oracle.jdbc.oci.driver"),

    /**
     * Property key for a crash after loading Oracle JDBC OCI (native) driver.
     */
    ERROR_ORACLE_JDBC_OCI_LOADING("error.oracle.jdbc.oci.loading"),

    /**
     * Property key for crash caused trying to dereference an invalid pointer.
     */
    ERROR_POINTER_INVALID("error.pointer.invalid"),

    /**
     * Property key for crash caused trying to dereference a null pointer.
     */
    ERROR_POINTER_NULL("error.pointer.null"),

    /**
     * Property key for PostgreSQL JDBC driver incompatible with JDK8.
     */
    ERROR_POSTGRESQL_JDBC_JDK8_INCOMPATIBLE("error.postgresql.jdbc.jdk8.incompatible"),
    /**
     * Property key for an error printing all threads.
     */
    ERROR_PRINTING_ALL_THREADS("error.printing.all.threads"),

    /**
     * Property key for an error printing compressed oops mode.
     */
    ERROR_PRINTING_COMPRESSED_OOPS_MODE("error.printing.compressed.oops.mode"),

    /**
     * Property key for an error printing date and time.
     */
    ERROR_PRINTING_DATE_AND_TIME("error.printing.date.and.time"),

    /**
     * Property key for an error printing heap information.
     */
    ERROR_PRINTING_HEAP_INFORMATION("error.printing.heap.information"),

    /**
     * Property key for an error printing memory info.
     */
    ERROR_PRINTING_MEMORY_INFO("error.printing.memory.info"),

    /**
     * Property key for an error printing os information.
     */
    ERROR_PRINTING_OS_INFORMATION("error.printing.os.information"),

    /**
     * Property key for an error printing problematic frame.
     */
    ERROR_PRINTING_PROBLEMATIC_FRAME("error.printing.problematic.frame"),

    /**
     * Property key for an error printing register info.
     */
    ERROR_PRINTING_REGISTER_INFO("error.printing.register.info"),

    /**
     * Property key for an error printing ring buffers.
     */
    ERROR_PRINTING_RING_BUFFERS("error.printing.ring.buffers"),

    /**
     * Property key for an error printing stack.
     */
    ERROR_PRINTING_STACK("error.printing.stack"),

    /**
     * Property key for a crash in PSPromotionManager::copy_to_survivor_space&lt;false&gt;(oopDesc*).
     */
    ERROR_PS_PROMOTION_MANAGER_COPY_TO_SURVIVOR_SPACE("error.ps_promotion_manager.copy_to_survivor_space"),

    /**
     * Property key for error calling pthread_getcpuclockid
     */
    ERROR_PTHREAD_GETCPUCLOCKID("error.pthread.getcpuclockid"),

    /**
     * Property key for an unsupported JDK running on RHEL7.
     */
    ERROR_RHEL7_JDK_VERSION("error.rhel7.jdk.version"),

    /**
     * Property key for RLIMIT_DATA not unlimited on Linux kernel 4.7+.
     */
    ERROR_RLIMIT_DATA_NOT_UNLIMITED("error.rlimit.data.not.unlimited"),

    /**
     * Property key for StackOverflowError.
     */
    ERROR_STACKOVERFLOW("error.stackoverflow"),

    /**
     * Property key for crash in StubRoutines.
     */
    ERROR_STUBROUTINES("error.stubroutines"),

    /**
     * Property key for timeout occurring during error reporting.
     */
    ERROR_TIMEOUT("error.timeout"),

    /**
     * Property key for crash in Wily/DX APM code.
     */
    ERROR_WILY("error.wily"),

    /**
     * Property key for AppDynamics instrumentation detected.
     */
    INFO_APP_DYNAMICS_DETECTED("info.app.dynamics.detected"),

    /**
     * Property key for AppDynamics instrumentation possible.
     */
    INFO_APP_DYNAMICS_POSSIBLE("info.app.dynamics.possible"),

    /**
     * Property key for async-profiler library detected.
     */
    INFO_ASYNC_PROFILER("info.async.profiler"),

    /**
     * Property key for cgroup memory limit.
     */
    INFO_CGROUP_MEMORY_LIMIT("info.cgroup.memory.limit"),

    /**
     * Property key for cgroup version.
     */
    INFO_CGROUP_VERSION("info.cgroup.version"),

    /**
     * Property key for a crash in Java code compiled with the AVX2 instruction set.
     */
    INFO_COMPILED_JAVA_CODE_AVX2("info.compiled.java.code.avx2"),

    /**
     * Property key for a JVM running in a container.
     */
    INFO_CONTAINER("info.container"),

    /**
     * Property key for no cpu quota.
     */
    INFO_CPU_QUOTA_NO("info.cpu.quota.no"),

    /**
     * Property key for crashtestdummy.war forced crash.
     */
    INFO_CRASHTESTDUMMY("info.crashtestdummy"),

    /**
     * Property key for Apache Commons Database Database Connection Pool 2.
     */
    INFO_DBCP2("info.dbcp2"),

    /**
     * Property key for .NET (dot net) Common Language Runtime (CLR) library detected.
     */
    INFO_DOT_NET_CLR("info.dot.net.clr"),

    /**
     * Property key for Dynatrace detected.
     */
    INFO_DYNATRACE("info.dynatrace"),

    /**
     * Property key for RHEL fips mode.
     */
    INFO_FIPS_MODE("info.fips.mode"),

    /**
     * Property key for HyperV (Viridian) environment. Previously referred to as Windows Server Virtualization.
     */
    INFO_HYPERV("info.hyperv"),

    /**
     * Property key for IBM Toolkit for Java library detected.
     */
    INFO_IBM_TOOLKIT("info.ibm.toolkit"),

    /**
     * Property key for iText library detected.
     */
    INFO_ITEXT("info.itext"),

    /**
     * Property key for the _JAVA_SR_SIGNUM environment variable being used to map a signal to SIGUSR1 (suspend/resume).
     */
    INFO_JAVA_SR_SIGNO("info.java.sr.signum"),

    /**
     * Property key for 32-bit JDK.
     */
    INFO_JDK_32("info.jdk.32"),

    /**
     * Property key for a JDK that is more than 1 year older than the latest release.
     */
    INFO_JDK_ANCIENT("info.jdk.ancient"),

    /**
     * Property key for possible Java Foreign Function Interface (JFFI) usage.
     */
    INFO_JFFI("info.jffi"),

    /**
     * Property key for possible Java Native Interface (JNA) usage.
     */
    INFO_JNA("info.jna"),

    /**
     * Property key for Java Security Services (JSS) library detected.
     */
    INFO_JSS("info.jss"),

    /**
     * Property key for crash on JVM startup.
     */
    INFO_JVM_STARTUP_FAILS("info.jvm.startup.fails"),

    /**
     * Property key for the USERNAME environment variable different than the user the JVM process is running under.
     */
    INFO_JVM_USER_NE_USERNAME("info.jvm.user.ne.username"),

    /**
     * Property key for a large heap (&gt; 4GB), the JVM not configured to use large pages, and the Linux kernel
     * configured for all memory (every 'mmap' of every process) to use Transparent Hugepage (THP) large pages
     * (/sys/kernel/mm/transparent_hugepage/enabled = 'always').
     */
    INFO_LARGE_PAGES_CONSIDER_THP_OS_ALWAYS("info.large.pages.consider.thp.os.always"),

    /**
     * Property key for the JVM configured to use Transparent Huge Page (THP) large pages for JVM calls using madvise()
     * with the MADV_HUGEPAGE flag, and Linux kernel support is properly configured
     * (/sys/kernel/mm/transparent_hugepage/enabled = 'madvise'). This can cause memory bloat and performance issues
     * prior to JDK17u10 and JDK21u1. Reference: https://bugs.openjdk.org/browse/JDK-8312182.
     */
    INFO_LARGE_PAGES_THP_JVM_YES_OS_MADVISE("info.large.pages.thp.jvm.yes.os.madvise"),

    /**
     * Property key for the JVM configured to use Transparent Huge Page (THP) large pages for JVM calls using madvise()
     * with the MADV_HUGEPAGE flag, and the Linux kernel support is undetermined.
     */
    INFO_LARGE_PAGES_THP_JVM_YES_OS_UNDETERMINED("info.large.pages.thp.jvm.yes.os.undetermined"),

    /**
     * Property key for /etc/ld.so.preload being used to preload libraries.
     */
    INFO_LD_SO_PRELOAD("info.ld.so.preload"),

    /**
     * Property key for Microsoft SQL Server native driver detected.
     */
    INFO_MICROSOFT_SQL_SERVER_NATIVE("info.microsoft.sql.server.native"),

    /**
     * Property key for Google native libraries detected.
     */
    INFO_NATIVE_LIBRARIES_GOOGLE("info.native.libraries.google"),

    /**
     * Property key for JBoss native libraries detected.
     */
    INFO_NATIVE_LIBRARIES_JBOSS("info.native.libraries.jboss"),

    /**
     * Property key for Netty native libraries detected.
     */
    INFO_NATIVE_LIBRARIES_NETTY("info.native.libraries.netty"),

    /**
     * Property key for tomcat native libraries detected.
     */
    INFO_NATIVE_LIBRARIES_TOMCAT("info.native.libraries.tomcat"),

    /**
     * Property key for unknown native libraries detected.
     */
    INFO_NATIVE_LIBRARIES_UNKNOWN("info.native.libraries.unknown"),

    /**
     * Property key for VMware native libraries detected.
     */
    INFO_NATIVE_LIBRARIES_VMWARE("info.native.libraries.vmware"),

    /**
     * Property key for NUMA support conditionally enabled with -XX:+UseNUMA, but hardware checks to confirm NUMA
     * support (e.g. more than one node) failed and UseNUMA is set back to "false".
     */
    INFO_NUMA_ENABLED_OS_CHECK_FAILED("info.numa.enabled.os.check.failed"),

    /**
     * Property key for NUMA support conditionally enabled with -XX:+UseNUMA and hardware checks confirm NUMA support
     * (e.g. more than one node).
     */
    INFO_NUMA_ENABLED_OS_CHECK_PASSED("info.numa.enabled.os.check.passed"),

    /**
     * Property key for NUMA support conditionally enabled with -XX:+UseNUMA, but the result of the hardware checks to
     * confirm NUMA support (e.g. more than one node) is unknown.
     */
    INFO_NUMA_ENABLED_OS_CHECK_UNKNOWN("info.numa.enabled.os.check.unknown"),

    /**
     * Property key for OOME on startup when initial heap size equal to maximum heap size.
     */
    INFO_OOME_STARTUP_HEAP_MIN_EQUAL_MAX("info.oome.startup.heap.min.equal.max"),

    /**
     * Property key for no JVM options.
     */
    INFO_OPTS_NONE("info.opts.none"),

    /**
     * Property key for JVM options unknown (missing).
     */
    INFO_OPTS_UNKNOWN("info.opts.unknown"),

    /**
     * Property key for Oracle JDBC OCI (native) driver detected.
     */
    INFO_ORACLE_JDBC_OCI("info.oracle.jdbc.oci"),

    /**
     * Property key for MemTotal = CommitLimit. This is true when vm.overcommit_memory=2 and vm.overcommit_ratio=100.
     */
    INFO_OVERCOMMIT_DISABLED_RATIO_100("info.overcommit.disabled.ratio.100"),

    /**
     * Property key for Red Hat Certificate System, Red Hat Enterprise Linux (RHEL) Identity Management (IdM), or
     * upstream Dogtag Certificate System detected.
     */
    INFO_PKI_TOMCAT("info.pki_tomcat"),

    /**
     * Property key for PostgreSQL connection.
     */
    INFO_POSTGRESQL_CONNECTION("info.postgresql.connection"),

    /**
     * Property key for Red Hat build of OpenJDK on CentOS.
     */
    INFO_RH_BUILD_CENTOS("info.rh.build.centos"),

    /**
     * Property key for Red Hat build of OpenJDK on Hummingbird.
     */
    INFO_RH_BUILD_HUMMINGBIRD("info.rh.build.hummingbird"),

    /**
     * Property key for Red Hat build of OpenJDK Linux zip install.
     */
    INFO_RH_BUILD_LINUX_ZIP("info.rh.build.linux.zip"),

    /**
     * Property key for Red Hat build of OpenJDK Linux zip install or build from rpm (e.g. jlink custom runtime).
     * Indistinguishable in recent builds due to both being built on the same day with "00:00:00" timestamp.
     */
    INFO_RH_BUILD_LINUX_ZIP_OR_RPM_BASED("info.rh.build.linux.zip.or.rpm.based"),

    /**
     * Property key for a JDK that is not a RH build.
     */
    INFO_RH_BUILD_NOT("info.rh.build.not"),

    /**
     * Property key for a JDK that is possibly a RH build.
     */
    INFO_RH_BUILD_POSSIBLE("info.rh.build.possible"),

    /**
     * Property key for Red Hat build of OpenJDK from rpm (e.g. jlink custom runtime).
     */
    INFO_RH_BUILD_RPM_BASED("info.rh.build.rpm.based"),

    /**
     * Property key for Red Hat build of OpenJDK rpm install.
     */
    INFO_RH_BUILD_RPM_INSTALL("info.rh.build.rpm.install"),

    /**
     * Property key for Red Hat build of OpenJDK Windows zip install.
     */
    INFO_RH_BUILD_WINDOWS_ZIP("info.rh.build.windows.zip"),

    /**
     * Property key for -XX:+UnlockExperimentalVMOptions -XX:+UseShenandoahGC on a RH build.
     */
    INFO_RH_OPT_EXPERIMENTAL_SHENANDOAH("info.rh.opt.experimental.shenandoah"),

    /**
     * Property key RHEL9 + JDK8.
     */
    INFO_RHEL9_JDK8("info.rhel9.jdk8"),

    /**
     * Property key for JVM crash during shutdown safepoint.
     */
    INFO_SHUTDOWN("info.shutdown"),

    /**
     * Property key for BUS_ADDRERR.
     */
    INFO_SIGCODE_BUS_ADDERR("info.sigcode.bus.adrerr"),

    /**
     * Property key for BUS_ADDR crash on linux.
     */
    INFO_SIGCODE_BUS_ADDERR_LINUX("info.sigcode.bus.adrerr.linux"),

    /**
     * Property key for BUS_ADRALN.
     */
    INFO_SIGCODE_BUS_ADRALN("info.sigcode.bus.adraln"),

    /**
     * Property key for BUS_OBJERR.
     */
    INFO_SIGCODE_BUS_OBJERR("info.sigcode.bus.objerr"),

    /**
     * Property key for FPE_INTDIV.
     */
    INFO_SIGCODE_FPE_INTDIV("info.sigcode.fpe.intdiv"),

    /**
     * Property key for ILL_ILLOPN
     */
    INFO_SIGCODE_ILL_ILLOPN("info.sigcode.ill.illopn"),

    /**
     * Property key for SEGV_ACCERR.
     */
    INFO_SIGCODE_SEGV_ACCERR("info.sigcode.segv.accerr"),

    /**
     * Property key for SEGV_MAPERR.
     */
    INFO_SIGCODE_SEGV_MAPERR("info.sigcode.segv.maperr"),

    /**
     * Property key for SI_KERNEL crash.
     */
    INFO_SIGCODE_SI_KERNEL("info.sigcode.si.kernel"),

    /**
     * Property key for SI_TKILL crash.
     */
    INFO_SIGCODE_SI_TKILL("info.sigcode.si.tkill"),

    /**
     * Property key for SI_USER crash.
     */
    INFO_SIGCODE_SI_USER("info.sigcode.si.user"),

    /**
     * Property key for ACCESS_VIOLATION crash.
     */
    INFO_SIGNO_EXCEPTION_ACCESS_VIOLATION("info.signo.exception.access.violation"),

    /**
     * Property key for ACCESS_DOT_NET_CLR crash.
     */
    INFO_SIGNO_EXCEPTION_DOT_NET_CLR("info.signo.exception.dot.net.clr"),

    /**
     * Property key for STACK_OVERFLOW crash.
     */
    INFO_SIGNO_EXCEPTION_STACK_OVERFLOW("info.signo.exception.stack.overflow"),

    /**
     * Property key for SIGBUS crash.
     */
    INFO_SIGNO_SIGBUS("info.signo.sigbus"),

    /**
     * Property key for SIGFPE crash.
     */
    INFO_SIGNO_SIGFPE("info.signo.sigfpe"),

    /**
     * Property key for SIGILL crash.
     */
    INFO_SIGNO_SIGILL("info.signo.sigill"),

    /**
     * Property key for SIGSEGV crash.
     */
    INFO_SIGNO_SIGSEGV("info.signo.sigsegv"),

    /**
     * Property key for stack free space greater than stack size.
     */
    INFO_STACK_FREESPACE_GT_STACK_SIZE("info.stack.freespace.gt.stack.size"),

    /**
     * Property key for the stack not containing any VM code.
     */
    INFO_STACK_NO_VM_CODE("info.stack.no.vm.code"),

    /**
     * Property key for AWS block storage.
     */
    INFO_STORAGE_AWS("info.storage.aws"),

    /**
     * Property key for NFS storage.
     */
    INFO_STORAGE_NFS("info.storage.nfs"),

    /**
     * Property key for unknown storage.
     */
    INFO_STORAGE_UNKNOWN("info.storage.unknown"),

    /**
     * Property key for swapping disabled.
     */
    INFO_SWAP_DISABLED("info.swap.disabled"),

    /**
     * Property key for swapping disabled in a container.
     */
    INFO_SWAP_DISABLED_CONTAINER("info.swap.disabled.container"),

    /**
     * Property key for 5% &lt; swapping &lt; 20%.
     */
    INFO_SWAPPING("info.swapping"),

    /**
     * Property key for many threads (&gt;1,000).
     */
    INFO_THREADS_MANY("info.threads.many"),

    /**
     * Property key for truncated fatal error log.
     */
    INFO_TRUNCATED("info.truncated"),

    /**
     * Property key for a crash happening during a bulk operation when the compiler has to recompile previously compiled
     * code due to the compiled code no longer being valid (e.g. a dynamic object has changed) or with tiered
     * compilation when client compiled code is replaced with server compiled code.
     */
    INFO_VM_OPERATION_BULK_REVOKE_BIAS("info.vm.operation.bulk.revoke.bias"),

    /**
     * Property key for a crash happening during a concurrent GC stop-the-world operation (e.g. remark, cleanup).
     */
    INFO_VM_OPERATION_CONCURRENT_GC("info.vm.operation.concurrent.gc"),

    /**
     * Property key for a crash happening during a heap dump operation that was invoked manually (e.g. jcmd, jmap).
     */
    INFO_VM_OPERATION_HEAP_DUMP_ATTACH_LISTENER("info.vm.operation.heap.dump.attach.listener"),

    /**
     * Property key for a crash happening during a heap dump operation that was invoked due to
     * "java.lang.OutOfMemoryError" in combination with -XX:+HeapDumpOnOutOfMemoryError.
     */
    INFO_VM_OPERATION_HEAP_DUMP_OOME("info.vm.operation.heap.dump.oome"),

    /**
     * Property key for a crash happening during a heap dump operation that was _not_ invoked manually (e.g. jcmd, jmap)
     * or due to "java.lang.OutOfMemoryError" in combination with -XX:+HeapDumpOnOutOfMemoryError.
     */
    INFO_VM_OPERATION_HEAP_DUMP_OTHER("info.vm.operation.heap.dump.other"),

    /**
     * Property key for a crash happening during a thread dump initiated by jcmd, jstack, or "kill -3".
     */
    INFO_VM_OPERATION_PRINT_THREADS("info.vm.operation.print.threads"),

    /**
     * Property key for a crash during a thread dump initiated by ThreadMXBean.dumpAllThreads().
     */
    INFO_VM_OPERATION_THREAD_DUMP("info.vm.operation.thread.dump"),

    /**
     * Property key for VMWare environment.
     */
    INFO_VMWARE("info.vmware"),

    /**
     * Property key for Wily/DX APM detected.
     */
    INFO_WILY("info.wily"),

    /**
     * Property key for async-profiler code in stack.
     */
    WARN_ASYNC_PROFILER("warn.async.profiler"),

    /**
     * Property key for CMS collector running in incremental mode.
     */
    WARN_CMS_INCREMENTAL_MODE("warn.cms.incremental.mode"),

    /**
     * Property key for no evidence the JDK debug symbols are installed.
     */
    WARN_DEBUG_SYMBOLS("warn.jdk.debug.symbols"),

    /**
     * Property key for .NET (dot net) Common Language Runtime (CLR) in stack.
     */
    WARN_DOT_NET_CLR("warn.dot.net.clr"),

    /**
     * Property key for Dynatrace code in stack.
     */
    WARN_DYNATRACE("warn.dynatrace"),

    /**
     * Property key for experimental options being set by ergonomics.
     */
    WARN_EXPERIMENTAL_ERGONOMIC("warn.experimental.ergonomic"),

    /**
     * Property key for the OS configured to use explicit huge pages, but the JVM is not.
     */
    WARN_EXPLICIT_HUGE_PAGES_OS_YES_JVM_NO("warn.explicit.huge.pages.os.yes.jvm.no"),

    /**
     * Property key for a fatal error log that is more than 30 days old.
     */
    WARN_FATAL_ERROR_LOG_ANCIENT("warn.fatal.error.log.ancient"),

    /**
     * Property key for heap + metaspace &gt; physical memory (no swap).
     */
    WARN_HEAP_PLUS_METASPACE_GT_PHYSICAL_MEMORY_NOSWAP("warn.heap.plus.metaspace.gt.physical.memory.noswap"),

    /**
     * Property key for heap + metaspace &gt; physical memory (including swap).
     */
    WARN_HEAP_PLUS_METASPACE_GT_PHYSICAL_MEMORY_SWAP("warn.heap.plus.metaspace.gt.physical.memory.swap"),

    /**
     * Property key for iText code in stack.
     */
    WARN_ITEXT("warn.itext"),

    /**
     * Property key for a JDK that is not the latest JDK release.
     */
    WARN_JDK_NOT_LATEST("warn.jdk.not.latest"),

    /**
     * Property key for a JDK that is not a Long Term Support (LTS) version.
     */
    WARN_JDK_NOT_LTS("warn.jdk.not.lts"),

    /**
     * Property key for Java Security Services (JSS) code in stack.
     */
    WARN_JSS("warn.jss"),

    /**
     * Property key for Kubernetes Quality of Service (QoS) not Guaranteed.
     */
    WARN_KUBERNETES_QOS_GUARANTEED_NOT("warn.kubernetes.qos.guaranteed.not"),

    /**
     * Property key for Lucene code in stack.
     */
    WARN_LUCENE("warn.lucene"),

    /**
     * Property key for the number of memory map areas (lines) output in the Dynamic Libraries section very close to the
     * max_map_count limit.
     */
    WARN_MAX_MAP_COUNT_RLIMIT("warn.max.map.count.rlimit"),

    /**
     * Property key for the number of memory map areas (lines) output in the Dynamic Libraries section very close to the
     * default max_map_count limit (65,530).
     */
    WARN_MAX_MAP_COUNT_RLIMIT_POSSIBLE("warn.max.map.count.rlimit.possible"),

    /**
     * Property key for external processes consuming significant amounts of memory (&gt;10%).
     */
    WARN_MEMORY_EXTERNAL("warn.memory.external"),

    /**
     * Property key mmapped files in a deleted state.
     */
    WARN_MMAP_DELETED("warn.mmap.deleted"),

    /**
     * Property key for OOM with G1 collector.
     */
    WARN_OOM_G1("warn.oom.g1"),

    /**
     * Property key for crash when connecting to Oracle database using the JDBC OCI (native) driver.
     */
    WARN_ORACLE_JDBC_OCI_CONNECION("warn.oracle.jdbc.oci.connection"),

    /**
     * Property key Windows small page file.
     */
    WARN_PAGE_FILE_SMALL("warn.page.file.small"),

    /**
     * Property key RHEL/JDK rpm version mismatch.
     */
    WARN_RHEL_JDK_RPM_MISMATCH("warn.rhel.jdk.rpm.mismatch"),

    /**
     * Property key for a JDK that is deployed on RHEL6.
     */
    WARN_RHEL6("warn.rhel6"),

    /**
     * Property key for RHEL7 not last minor release 7.9.
     */
    WARN_RHEL7_ELS_UNSUPPORTED_VERSION("warn.rhel7.els.unsupported.version"),

    /**
     * Property key for using the CMS collector when swap is disabled.
     */
    WARN_SWAP_DISABLED_CMS("warn.swap.disabled.cms"),

    /**
     * Property key for using the G1 collector when swap is disabled.
     */
    WARN_SWAP_DISABLED_G1("warn.swap.disabled.g1"),

    /**
     * Property key for JVM process swapped out memory.
     */
    WARN_SWAPPED_OUT("warn.swapped.out"),

    /**
     * Property key for OS/container swapping &gt;= 20%.
     */
    WARN_SWAPPING("warn.swapping"),

    /**
     * Property key for the Linux kernel configured to use direct compaction for every Transparent Hugepage (THP)
     * allocation failure (/sys/kernel/mm/transparent_hugepage/defrag = 'always').
     */
    WARN_THP_OS_DEFRAG_ALWAYS("warn.thp.os.defrag.always"),

    /**
     * Property key for the Linux kernel is configured for all memory (every 'mmap' of every process) to use Transparent
     * Hugepage (THP) large pages (/sys/kernel/mm/transparent_hugepage/enabled = 'always') on a JDK version known to
     * cause memory bloat and performance issues or JDK version undetermined. Fixed in JDK17u10 and JDK21u1. Reference:
     * https://bugs.openjdk.org/browse/JDK-8312182.
     */
    WARN_THP_OS_ENABLED_ALWAYS("warn.thp.os.enabled.always"),

    /**
     * Property key for many threads (&gt;5,000).
     */
    WARN_THREADS_MANY("warn.threads.many"),

    /**
     * Property key for unidentified line(s) needing reporting.
     */
    WARN_UNIDENTIFIED_LOG_LINE("warn.unidentified.log.line"),

    /**
     * Property key for thread dumps being generated &gt;= 1/sec, effectively continuously profiling the application.
     */
    WARN_VM_OPERATION_THREAD_DUMP_FREQUENCY("warn.vm.operation.thread.dump.frequency"),

    /**
     * Property key for a crash happening during a thread dump operation initiated by an external tool calling the JVM
     * tool interface (JVM TI).
     */
    WARN_VM_OPERATION_THREAD_DUMP_JVMTI("warn.vm.operation.thread.dump.jvmti"),

    /**
     * Property key for Wily/DX APM code in stack.
     */
    WARN_WILY("warn.wily");

    private String key;

    private Analysis(final String key) {
        this.key = key;
    }

    /**
     * @return Analysis property file key.
     */
    public String getKey() {
        return key;
    }

    /**
     * @return Analysis property file value.
     */
    public String getValue() {
        return KrashUtil.getPropertyValue(Constants.ANALYSIS_PROPERTY_FILE, key);
    }

    @Override
    public String toString() {
        return this.getKey();
    }
}
