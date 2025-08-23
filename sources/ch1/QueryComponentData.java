package ch1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.Error;
import ma.InterfaceC46510y0;
import ma.InterfaceC46510y0.a;
import org.jetbrains.annotations.NotNull;

/* compiled from: QueryResponse.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001e\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0005B\u007f\u0012\b\u0010\u0006\u001a\u0004\u0018\u00018\u0001\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\n\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00018\u0000\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00018\u00018\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\b\u0010$R\u001a\u0010\t\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b\t\u0010$R(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R(\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u001c\u0010\u000e\u001a\u0004\u0018\u00018\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b\"\u00102R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b\u001e\u00105¨\u00066"}, m122960d2 = {"Lch1/b;", "Lma/y0$a;", "Data", "", "CustomData", "Lch1/c;", "customData", "", "isLast", "isFromCache", "", "", "inputParams", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "data", "", "Lma/h0;", "errors", "", "exception", "<init>", "(Ljava/lang/Object;ZZLjava/util/Map;Ljava/util/Map;Lma/y0$a;Ljava/util/List;Ljava/lang/Throwable;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "getCustomData", "()Ljava/lang/Object;", "b", "Z", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/Map;", "getInputParams", "()Ljava/util/Map;", "e", "getExtensions", PhoneLaunchActivity.TAG, "Lma/y0$a;", "getData", "()Lma/y0$a;", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "integral"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ch1.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class QueryComponentData<Data extends InterfaceC46510y0.a, CustomData> implements InterfaceC8198c<Data> {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final CustomData customData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isLast;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isFromCache;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, Object> inputParams;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, Object> extensions;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Data data;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<Error> errors;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Throwable exception;

    public QueryComponentData(CustomData customdata, boolean z14, boolean z15, @NotNull Map<String, ? extends Object> inputParams, @NotNull Map<String, ? extends Object> extensions, Data data, List<Error> list, Throwable th4) {
        Intrinsics.checkNotNullParameter(inputParams, "inputParams");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.customData = customdata;
        this.isLast = z14;
        this.isFromCache = z15;
        this.inputParams = inputParams;
        this.extensions = extensions;
        this.data = data;
        this.errors = list;
        this.exception = th4;
    }

    @Override // ch1.InterfaceC8198c
    /* renamed from: a, reason: from getter */
    public Throwable getException() {
        return this.exception;
    }

    @Override // ch1.InterfaceC8198c
    /* renamed from: b */
    public List<Error> mo33558b() {
        return this.errors;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueryComponentData)) {
            return false;
        }
        QueryComponentData queryComponentData = (QueryComponentData) other;
        return Intrinsics.m123810e(this.customData, queryComponentData.customData) && this.isLast == queryComponentData.isLast && this.isFromCache == queryComponentData.isFromCache && Intrinsics.m123810e(this.inputParams, queryComponentData.inputParams) && Intrinsics.m123810e(this.extensions, queryComponentData.extensions) && Intrinsics.m123810e(this.data, queryComponentData.data) && Intrinsics.m123810e(this.errors, queryComponentData.errors) && Intrinsics.m123810e(this.exception, queryComponentData.exception);
    }

    public int hashCode() {
        CustomData customdata = this.customData;
        int iHashCode = (((((((((customdata == null ? 0 : customdata.hashCode()) * 31) + Boolean.hashCode(this.isLast)) * 31) + Boolean.hashCode(this.isFromCache)) * 31) + this.inputParams.hashCode()) * 31) + this.extensions.hashCode()) * 31;
        Data data = this.data;
        int iHashCode2 = (iHashCode + (data == null ? 0 : data.hashCode())) * 31;
        List<Error> list = this.errors;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Throwable th4 = this.exception;
        return iHashCode3 + (th4 != null ? th4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "QueryComponentData(customData=" + this.customData + ", isLast=" + this.isLast + ", isFromCache=" + this.isFromCache + ", inputParams=" + this.inputParams + ", extensions=" + this.extensions + ", data=" + this.data + ", errors=" + this.errors + ", exception=" + this.exception + ")";
    }

    public /* synthetic */ QueryComponentData(Object obj, boolean z14, boolean z15, Map map, Map map2, InterfaceC46510y0.a aVar, List list, Throwable th4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i14 & 2) != 0 ? true : z14, (i14 & 4) != 0 ? false : z15, (i14 & 8) != 0 ? C41077t.m123590j() : map, (i14 & 16) != 0 ? C41077t.m123590j() : map2, (i14 & 32) != 0 ? null : aVar, (i14 & 64) != 0 ? C41063f.m123527n() : list, (i14 & 128) != 0 ? null : th4);
    }
}
