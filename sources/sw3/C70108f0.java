package sw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import pw3.AbstractC61524m;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;

/* compiled from: JsonElementSerializers.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lsw3/f0;", "Lnw3/d;", "Lsw3/d0;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "b", "(Lqw3/f;Lsw3/d0;)V", "Lqw3/e;", "decoder", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqw3/e;)Lsw3/d0;", "Lpw3/f;", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
/* renamed from: sw3.f0 */
/* loaded from: classes11.dex */
public final class C70108f0 implements InterfaceC56343d<C70104d0> {

    /* renamed from: a */
    @NotNull
    public static final C70108f0 f280696a = new C70108f0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC61517f descriptor = a.f280698b;

    /* compiled from: JsonElementSerializers.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0097\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0097\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0097\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0097\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0097\u0001¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0019\u001a\u00020\u00068\u0016X\u0097D¢\u0006\u0012\n\u0004\b\n\u0010\u0015\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\u001a8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u00128VX\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\u00128VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\u001fR\u0014\u0010$\u001a\u00020\u00048\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\f8VX\u0097\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Lsw3/f0$a;", "Lpw3/f;", "<init>", "()V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PhoneLaunchActivity.TAG, "(I)Ljava/lang/String;", "name", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)I", "", "", "g", "(I)Ljava/util/List;", "d", "(I)Lpw3/f;", "", "j", "(I)Z", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "getSerialName$annotations", "serialName", "Lpw3/m;", "h", "()Lpw3/m;", "kind", "b", "()Z", "isNullable", "isInline", "e", "()I", "elementsCount", "getAnnotations", "()Ljava/util/List;", "annotations", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw3.f0$a */
    public static final class a implements InterfaceC61517f {

        /* renamed from: b */
        @NotNull
        public static final a f280698b = new a();

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final String serialName = "kotlinx.serialization.json.JsonObject";

        /* renamed from: a */
        public final /* synthetic */ InterfaceC61517f f280700a = C58471a.m182798k(C58471a.m182785I(StringCompanionObject.f160334a), C70123r.f280720a).getDescriptor();

        @Override // pw3.InterfaceC61517f
        /* renamed from: b */
        public boolean mo192107b() {
            return this.f280700a.mo192107b();
        }

        @Override // pw3.InterfaceC61517f
        /* renamed from: c */
        public int mo192108c(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.f280700a.mo192108c(name);
        }

        @Override // pw3.InterfaceC61517f
        @NotNull
        /* renamed from: d */
        public InterfaceC61517f mo192109d(int index) {
            return this.f280700a.mo192109d(index);
        }

        @Override // pw3.InterfaceC61517f
        /* renamed from: e */
        public int getElementsCount() {
            return this.f280700a.getElementsCount();
        }

        @Override // pw3.InterfaceC61517f
        @NotNull
        /* renamed from: f */
        public String mo192111f(int index) {
            return this.f280700a.mo192111f(index);
        }

        @Override // pw3.InterfaceC61517f
        @NotNull
        /* renamed from: g */
        public List<Annotation> mo192112g(int index) {
            return this.f280700a.mo192112g(index);
        }

        @Override // pw3.InterfaceC61517f
        @NotNull
        public List<Annotation> getAnnotations() {
            return this.f280700a.getAnnotations();
        }

        @Override // pw3.InterfaceC61517f
        @NotNull
        /* renamed from: h */
        public AbstractC61524m getKind() {
            return this.f280700a.getKind();
        }

        @Override // pw3.InterfaceC61517f
        @NotNull
        /* renamed from: i */
        public String getSerialName() {
            return serialName;
        }

        @Override // pw3.InterfaceC61517f
        /* renamed from: isInline */
        public boolean getIsInline() {
            return this.f280700a.getIsInline();
        }

        @Override // pw3.InterfaceC61517f
        /* renamed from: j */
        public boolean mo192115j(int index) {
            return this.f280700a.mo192115j(index);
        }
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C70104d0 deserialize(@NotNull InterfaceC63335e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        C70124s.m218830g(decoder);
        return new C70104d0((Map) C58471a.m182798k(C58471a.m182785I(StringCompanionObject.f160334a), C70123r.f280720a).deserialize(decoder));
    }

    @Override // nw3.InterfaceC56356q
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull C70104d0 value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        C70124s.m218831h(encoder);
        C58471a.m182798k(C58471a.m182785I(StringCompanionObject.f160334a), C70123r.f280720a).serialize(encoder, value);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return descriptor;
    }
}
