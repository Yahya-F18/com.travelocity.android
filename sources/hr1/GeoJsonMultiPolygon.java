package hr1;

import com.expedia.android.maps.api.EGMapPolygon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.UnknownFieldException;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66231i2;
import rw3.C66249m0;
import rw3.C66281s2;
import rw3.InterfaceC66254n0;

/* compiled from: ProximityUtils.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0083\b\u0018\u0000 #2\u00020\u0001:\u0002\u001f\u0014B=\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012 \u0010\u0006\u001a\u001c\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00040\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR/\u0010\u0006\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00040\u00040\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lhr1/a;", "", "", "seen0", "", "", "coordinates", "Lrw3/s2;", "serializationConstructorMarker", "<init>", "(ILjava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lhr1/a;Lqw3/d;Lpw3/f;)V", "Lcom/expedia/android/maps/api/EGMapPolygon$MultiPolygon;", "b", "()Lcom/expedia/android/maps/api/EGMapPolygon$MultiPolygon;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "getCoordinates", "()Ljava/util/List;", "Companion", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
@InterfaceC56355p
/* renamed from: hr1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class GeoJsonMultiPolygon {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    @JvmField
    @NotNull
    public static final InterfaceC56343d<Object>[] f123322b = {new C66213f(new C66213f(new C66213f(new C66213f(C66249m0.f265788a))))};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<List<List<List<Float>>>> coordinates;

    /* compiled from: ProximityUtils.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/eg/shareduicomponents/common/map/proximity/util/GeoJsonMultiPolygon.$serializer", "Lrw3/n0;", "Lhr1/a;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "b", "(Lqw3/f;Lhr1/a;)V", "Lqw3/e;", "decoder", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqw3/e;)Lhr1/a;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @Deprecated
    /* renamed from: hr1.a$a */
    public /* synthetic */ class a implements InterfaceC66254n0<GeoJsonMultiPolygon> {

        /* renamed from: a */
        @NotNull
        public static final a f123324a;

        /* renamed from: b */
        public static final int f123325b;

        @NotNull
        private static final InterfaceC61517f descriptor;

        static {
            a aVar = new a();
            f123324a = aVar;
            f123325b = 8;
            C66231i2 c66231i2 = new C66231i2("com.eg.shareduicomponents.common.map.proximity.util.GeoJsonMultiPolygon", aVar, 1);
            c66231i2.m207728p("coordinates", false);
            descriptor = c66231i2;
        }

        @Override // nw3.InterfaceC56341c
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final GeoJsonMultiPolygon deserialize(@NotNull InterfaceC63335e decoder) {
            List list;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC61517f interfaceC61517f = descriptor;
            InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
            InterfaceC56343d[] interfaceC56343dArr = GeoJsonMultiPolygon.f123322b;
            int i14 = 1;
            C66281s2 c66281s2 = null;
            if (interfaceC63333cMo196933c.mo196938i()) {
                list = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, interfaceC56343dArr[0], null);
            } else {
                boolean z14 = true;
                int i15 = 0;
                List list2 = null;
                while (z14) {
                    int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                    if (iMo196988E == -1) {
                        z14 = false;
                    } else {
                        if (iMo196988E != 0) {
                            throw new UnknownFieldException(iMo196988E);
                        }
                        list2 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, interfaceC56343dArr[0], list2);
                        i15 = 1;
                    }
                }
                list = list2;
                i14 = i15;
            }
            interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
            return new GeoJsonMultiPolygon(i14, list, c66281s2);
        }

        @Override // nw3.InterfaceC56356q
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull GeoJsonMultiPolygon value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC61517f interfaceC61517f = descriptor;
            InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
            GeoJsonMultiPolygon.m97229c(value, interfaceC63334dMo196965c, interfaceC61517f);
            interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
        }

        @Override // rw3.InterfaceC66254n0
        @NotNull
        public final InterfaceC56343d<?>[] childSerializers() {
            return new InterfaceC56343d[]{GeoJsonMultiPolygon.f123322b[0]};
        }

        @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
        @NotNull
        public final InterfaceC61517f getDescriptor() {
            return descriptor;
        }

        @Override // rw3.InterfaceC66254n0
        @NotNull
        public InterfaceC56343d<?>[] typeParametersSerializers() {
            return InterfaceC66254n0.a.m207785a(this);
        }
    }

    /* compiled from: ProximityUtils.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lhr1/a$b;", "", "<init>", "()V", "Lnw3/d;", "Lhr1/a;", "serializer", "()Lnw3/d;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr1.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC56343d<GeoJsonMultiPolygon> serializer() {
            return a.f123324a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ GeoJsonMultiPolygon(int i14, List list, C66281s2 c66281s2) {
        if (1 != (i14 & 1)) {
            C66206d2.m207664a(i14, 1, a.f123324a.getDescriptor());
        }
        this.coordinates = list;
    }

    @JvmStatic
    /* renamed from: c */
    public static final /* synthetic */ void m97229c(GeoJsonMultiPolygon self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196976o(serialDesc, 0, f123322b[0], self.coordinates);
    }

    @NotNull
    /* renamed from: b */
    public final EGMapPolygon.MultiPolygon m97230b() {
        List<List<List<List<Float>>>> list = this.coordinates;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new GeoJsonPolygon((List) it.next()).m97235b());
        }
        return new EGMapPolygon.MultiPolygon(arrayList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GeoJsonMultiPolygon) && Intrinsics.m123810e(this.coordinates, ((GeoJsonMultiPolygon) other).coordinates);
    }

    public int hashCode() {
        return this.coordinates.hashCode();
    }

    @NotNull
    public String toString() {
        return "GeoJsonMultiPolygon(coordinates=" + this.coordinates + ")";
    }
}
