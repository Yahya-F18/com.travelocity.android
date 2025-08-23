package com.expedia.bookings.egtnl;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;

/* compiled from: ExperimentMetadata.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000243B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fBK\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003¢\u0006\u0004\b \u0010!JH\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u001bJ\u001a\u0010)\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b/\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b0\u0010\u001eR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b2\u0010!¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/egtnl/Instance;", "", "", "instanceId", "runTypeId", "", "pause", "aborted", "", "Lcom/expedia/bookings/egtnl/Treatment;", "treatments", "<init>", "(IIZZLjava/util/List;)V", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(IIIZZLjava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$project_travelocityRelease", "(Lcom/expedia/bookings/egtnl/Instance;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()I", "component2", "component3", "()Z", "component4", "component5", "()Ljava/util/List;", "copy", "(IIZZLjava/util/List;)Lcom/expedia/bookings/egtnl/Instance;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getInstanceId", "getRunTypeId", "Z", "getPause", "getAborted", "Ljava/util/List;", "getTreatments", "Companion", "$serializer", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class Instance {

    @InterfaceC55851c("aborted")
    private final boolean aborted;

    @InterfaceC55851c("instanceId")
    private final int instanceId;

    @InterfaceC55851c("pause")
    private final boolean pause;

    @InterfaceC55851c("runTypeId")
    private final int runTypeId;

    @InterfaceC55851c("treatments")
    @NotNull
    private final List<Treatment> treatments;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, null, null, new C66213f(Treatment$$serializer.INSTANCE)};

    /* compiled from: ExperimentMetadata.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/egtnl/Instance$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/egtnl/Instance;", "serializer", "()Lnw3/d;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<Instance> serializer() {
            return Instance$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ Instance(int i14, int i15, int i16, boolean z14, boolean z15, List list, C66281s2 c66281s2) {
        if (31 != (i14 & 31)) {
            C66206d2.m207664a(i14, 31, Instance$$serializer.INSTANCE.getDescriptor());
        }
        this.instanceId = i15;
        this.runTypeId = i16;
        this.pause = z14;
        this.aborted = z15;
        this.treatments = list;
    }

    public static /* synthetic */ Instance copy$default(Instance instance, int i14, int i15, boolean z14, boolean z15, List list, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = instance.instanceId;
        }
        if ((i16 & 2) != 0) {
            i15 = instance.runTypeId;
        }
        if ((i16 & 4) != 0) {
            z14 = instance.pause;
        }
        if ((i16 & 8) != 0) {
            z15 = instance.aborted;
        }
        if ((i16 & 16) != 0) {
            list = instance.treatments;
        }
        List list2 = list;
        boolean z16 = z14;
        return instance.copy(i14, i15, z16, z15, list2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$project_travelocityRelease(Instance self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196971j(serialDesc, 0, self.instanceId);
        output.mo196971j(serialDesc, 1, self.runTypeId);
        output.mo196970i(serialDesc, 2, self.pause);
        output.mo196970i(serialDesc, 3, self.aborted);
        output.mo196976o(serialDesc, 4, interfaceC56343dArr[4], self.treatments);
    }

    /* renamed from: component1, reason: from getter */
    public final int getInstanceId() {
        return this.instanceId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getRunTypeId() {
        return this.runTypeId;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getPause() {
        return this.pause;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getAborted() {
        return this.aborted;
    }

    @NotNull
    public final List<Treatment> component5() {
        return this.treatments;
    }

    @NotNull
    public final Instance copy(int instanceId, int runTypeId, boolean pause, boolean aborted, @NotNull List<Treatment> treatments) {
        Intrinsics.checkNotNullParameter(treatments, "treatments");
        return new Instance(instanceId, runTypeId, pause, aborted, treatments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Instance)) {
            return false;
        }
        Instance instance = (Instance) other;
        return this.instanceId == instance.instanceId && this.runTypeId == instance.runTypeId && this.pause == instance.pause && this.aborted == instance.aborted && Intrinsics.m123810e(this.treatments, instance.treatments);
    }

    public final boolean getAborted() {
        return this.aborted;
    }

    public final int getInstanceId() {
        return this.instanceId;
    }

    public final boolean getPause() {
        return this.pause;
    }

    public final int getRunTypeId() {
        return this.runTypeId;
    }

    @NotNull
    public final List<Treatment> getTreatments() {
        return this.treatments;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.instanceId) * 31) + Integer.hashCode(this.runTypeId)) * 31) + Boolean.hashCode(this.pause)) * 31) + Boolean.hashCode(this.aborted)) * 31) + this.treatments.hashCode();
    }

    @NotNull
    public String toString() {
        return "Instance(instanceId=" + this.instanceId + ", runTypeId=" + this.runTypeId + ", pause=" + this.pause + ", aborted=" + this.aborted + ", treatments=" + this.treatments + ")";
    }

    public Instance(int i14, int i15, boolean z14, boolean z15, @NotNull List<Treatment> treatments) {
        Intrinsics.checkNotNullParameter(treatments, "treatments");
        this.instanceId = i14;
        this.runTypeId = i15;
        this.pause = z14;
        this.aborted = z15;
        this.treatments = treatments;
    }
}
