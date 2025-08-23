package iu1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ku1.InterfaceC42177a;
import ku1.InterfaceC42178b;
import lt1.C45277j;
import org.jetbrains.annotations.NotNull;
import re.CreditCardVisibleConditions;

/* compiled from: ModuleState.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001b\b\u0081\b\u0018\u00002\u00020\u0001By\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0012\b\u0002\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0082\u0001\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\u0012\b\u0002\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00072\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\"\u001a\u0004\b#\u0010\u001bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b&\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010\u001bR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b+\u0010\u001bR!\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b#\u0010(\u001a\u0004\b,\u0010*R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b%\u0010-\u001a\u0004\b0\u0010/R+\u00106\u001a\u00020\r2\u0006\u00101\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u00102\u001a\u0004\b3\u0010/\"\u0004\b4\u00105¨\u00067"}, m122960d2 = {"Liu1/b;", "", "", "moduleId", "title", "description", "heading", "", "Lku1/a;", "inputFields", "parentId", "Lre/uq;", "visibilityConditions", "", "initialVisibility", "isRequired", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZZ)V", "id", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/util/List;", "", "m", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZZ)Liu1/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "b", "i", "d", "e", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "h", "j", "Z", "getInitialVisibility", "()Z", "k", "<set-?>", "Ln0/i1;", "l", "n", "(Z)V", "isVisible", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iu1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ModuleState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String moduleId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<InterfaceC42177a> inputFields;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String parentId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<CreditCardVisibleConditions> visibilityConditions;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean initialVisibility;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean isRequired;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isVisible;

    public ModuleState() {
        this(null, null, null, null, null, null, null, false, false, 511, null);
    }

    /* renamed from: b */
    public static /* synthetic */ ModuleState m106255b(ModuleState moduleState, String str, String str2, String str3, String str4, List list, String str5, List list2, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = moduleState.moduleId;
        }
        if ((i14 & 2) != 0) {
            str2 = moduleState.title;
        }
        if ((i14 & 4) != 0) {
            str3 = moduleState.description;
        }
        if ((i14 & 8) != 0) {
            str4 = moduleState.heading;
        }
        if ((i14 & 16) != 0) {
            list = moduleState.inputFields;
        }
        if ((i14 & 32) != 0) {
            str5 = moduleState.parentId;
        }
        if ((i14 & 64) != 0) {
            list2 = moduleState.visibilityConditions;
        }
        if ((i14 & 128) != 0) {
            z14 = moduleState.initialVisibility;
        }
        if ((i14 & 256) != 0) {
            z15 = moduleState.isRequired;
        }
        boolean z16 = z14;
        boolean z17 = z15;
        String str6 = str5;
        List list3 = list2;
        List list4 = list;
        String str7 = str3;
        return moduleState.m106256a(str, str2, str7, str4, list4, str6, list3, z16, z17);
    }

    @NotNull
    /* renamed from: a */
    public final ModuleState m106256a(@NotNull String moduleId, String title, String description, String heading, @NotNull List<? extends InterfaceC42177a> inputFields, String parentId, List<CreditCardVisibleConditions> visibilityConditions, boolean initialVisibility, boolean isRequired) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Intrinsics.checkNotNullParameter(inputFields, "inputFields");
        return new ModuleState(moduleId, title, description, heading, inputFields, parentId, visibilityConditions, initialVisibility, isRequired);
    }

    /* renamed from: c */
    public final List<CreditCardVisibleConditions> m106257c(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        List<CreditCardVisibleConditions> list = this.visibilityConditions;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            CreditCardVisibleConditions c65053uq = (CreditCardVisibleConditions) obj;
            if (Intrinsics.m123810e(id4, c65053uq != null ? c65053uq.getFieldId() : null)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.m123355s0(arrayList);
    }

    /* renamed from: d, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: e, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModuleState)) {
            return false;
        }
        ModuleState moduleState = (ModuleState) other;
        return Intrinsics.m123810e(this.moduleId, moduleState.moduleId) && Intrinsics.m123810e(this.title, moduleState.title) && Intrinsics.m123810e(this.description, moduleState.description) && Intrinsics.m123810e(this.heading, moduleState.heading) && Intrinsics.m123810e(this.inputFields, moduleState.inputFields) && Intrinsics.m123810e(this.parentId, moduleState.parentId) && Intrinsics.m123810e(this.visibilityConditions, moduleState.visibilityConditions) && this.initialVisibility == moduleState.initialVisibility && this.isRequired == moduleState.isRequired;
    }

    @NotNull
    /* renamed from: f */
    public final List<InterfaceC42177a> m106260f() {
        return this.inputFields;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getModuleId() {
        return this.moduleId;
    }

    /* renamed from: h, reason: from getter */
    public final String getParentId() {
        return this.parentId;
    }

    public int hashCode() {
        int iHashCode = this.moduleId.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.heading;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.inputFields.hashCode()) * 31;
        String str4 = this.parentId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<CreditCardVisibleConditions> list = this.visibilityConditions;
        return ((((iHashCode5 + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.initialVisibility)) * 31) + Boolean.hashCode(this.isRequired);
    }

    /* renamed from: i, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: j */
    public final List<CreditCardVisibleConditions> m106264j() {
        return this.visibilityConditions;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getIsRequired() {
        return this.isRequired;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public final boolean m106266l() {
        return ((Boolean) this.isVisible.getValue()).booleanValue();
    }

    /* renamed from: m */
    public final void m106267m() {
        Iterator<T> it = C45277j.m142996a(this.inputFields).iterator();
        while (it.hasNext()) {
            ((InterfaceC42178b) it.next()).resetState();
        }
    }

    /* renamed from: n */
    public final void m106268n(boolean z14) {
        this.isVisible.setValue(Boolean.valueOf(z14));
    }

    @NotNull
    public String toString() {
        return "ModuleState(moduleId=" + this.moduleId + ", title=" + this.title + ", description=" + this.description + ", heading=" + this.heading + ", inputFields=" + this.inputFields + ", parentId=" + this.parentId + ", visibilityConditions=" + this.visibilityConditions + ", initialVisibility=" + this.initialVisibility + ", isRequired=" + this.isRequired + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ModuleState(@NotNull String moduleId, String str, String str2, String str3, @NotNull List<? extends InterfaceC42177a> inputFields, String str4, List<CreditCardVisibleConditions> list, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        Intrinsics.checkNotNullParameter(inputFields, "inputFields");
        this.moduleId = moduleId;
        this.title = str;
        this.description = str2;
        this.heading = str3;
        this.inputFields = inputFields;
        this.parentId = str4;
        this.visibilityConditions = list;
        this.initialVisibility = z14;
        this.isRequired = z15;
        this.isVisible = C53513x2.m167685f(Boolean.valueOf(z14), null, 2, null);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ ModuleState(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.util.List r6, java.lang.String r7, java.util.List r8, boolean r9, boolean r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r1 = this;
            r12 = r11 & 1
            if (r12 == 0) goto La
            kotlin.jvm.internal.StringCompanionObject r2 = kotlin.jvm.internal.StringCompanionObject.f160334a
            java.lang.String r2 = lt1.C45278k.m142997a(r2)
        La:
            r12 = r11 & 2
            r0 = 0
            if (r12 == 0) goto L10
            r3 = r0
        L10:
            r12 = r11 & 4
            if (r12 == 0) goto L15
            r4 = r0
        L15:
            r12 = r11 & 8
            if (r12 == 0) goto L1a
            r5 = r0
        L1a:
            r12 = r11 & 16
            if (r12 == 0) goto L22
            java.util.List r6 = kotlin.collections.C41063f.m123527n()
        L22:
            r12 = r11 & 32
            if (r12 == 0) goto L27
            r7 = r0
        L27:
            r12 = r11 & 64
            if (r12 == 0) goto L2c
            r8 = r0
        L2c:
            r12 = r11 & 128(0x80, float:1.794E-43)
            r0 = 0
            if (r12 == 0) goto L32
            r9 = r0
        L32:
            r11 = r11 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L41
            r12 = r0
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L4b
        L41:
            r12 = r10
            r11 = r9
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L4b:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: iu1.ModuleState.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, java.util.List, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
