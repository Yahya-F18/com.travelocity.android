package b92;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ResidencyDetailsInput;
import org.jetbrains.annotations.NotNull;
import p518pu.InsuranceQuery;

/* compiled from: InsurtechCache.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f\"\u0004\b \u0010!R\"\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\"¨\u0006#"}, m122960d2 = {"Lb92/a;", "", "", "isInsuranceTaken", "Lb92/h;", "lastSuccessfulResidency", "", "", "Lpu/a$f;", "cacheMap", "<init>", "(Ljava/lang/Boolean;Lb92/h;Ljava/util/Map;)V", "b", "()Z", "residencyData", "data", "", PhoneLaunchActivity.TAG, "(Lb92/h;Lpu/a$f;)V", "regionCode", "e", "(Ljava/lang/String;)Lpu/a$f;", "d", "(Ljava/lang/String;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Boolean;", "g", "(Ljava/lang/Boolean;)V", "Lb92/h;", "()Lb92/h;", "setLastSuccessfulResidency$insurtech_productionRelease", "(Lb92/h;)V", "Ljava/util/Map;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: b92.a */
/* loaded from: classes19.dex */
public final class C6246a {

    /* renamed from: a, reason: from kotlin metadata */
    public Boolean isInsuranceTaken;

    /* renamed from: b, reason: from kotlin metadata */
    public ResidencyData lastSuccessfulResidency;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<String, InsuranceQuery.Data> cacheMap;

    public C6246a(Boolean bool, ResidencyData residencyData, @NotNull Map<String, InsuranceQuery.Data> cacheMap) {
        Intrinsics.checkNotNullParameter(cacheMap, "cacheMap");
        this.isInsuranceTaken = bool;
        this.lastSuccessfulResidency = residencyData;
        this.cacheMap = cacheMap;
    }

    /* renamed from: a, reason: from getter */
    public final ResidencyData getLastSuccessfulResidency() {
        return this.lastSuccessfulResidency;
    }

    /* renamed from: b */
    public final boolean m27479b() {
        Boolean bool = this.isInsuranceTaken;
        return bool == null || !bool.booleanValue();
    }

    /* renamed from: c, reason: from getter */
    public final Boolean getIsInsuranceTaken() {
        return this.isInsuranceTaken;
    }

    /* renamed from: d */
    public final boolean m27481d(String regionCode) {
        return this.cacheMap.get(regionCode) != null;
    }

    /* renamed from: e */
    public final InsuranceQuery.Data m27482e(String regionCode) {
        return this.cacheMap.get(regionCode);
    }

    /* renamed from: f */
    public final void m27483f(ResidencyData residencyData, @NotNull InsuranceQuery.Data data) {
        ResidencyDetailsInput residencyDetailsInput;
        AbstractC46506w0<String> abstractC46506w0M153111b;
        Intrinsics.checkNotNullParameter(data, "data");
        String strM146515a = (residencyData == null || (residencyDetailsInput = residencyData.getResidencyDetailsInput()) == null || (abstractC46506w0M153111b = residencyDetailsInput.m153111b()) == null) ? null : abstractC46506w0M153111b.m146515a();
        if (m27479b() && !m27481d(strM146515a)) {
            this.cacheMap.put(strM146515a, data);
        }
        this.lastSuccessfulResidency = residencyData;
    }

    /* renamed from: g */
    public final void m27484g(Boolean bool) {
        this.isInsuranceTaken = bool;
    }

    public /* synthetic */ C6246a(Boolean bool, ResidencyData residencyData, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : bool, (i14 & 2) != 0 ? null : residencyData, (i14 & 4) != 0 ? new LinkedHashMap() : map);
    }
}
