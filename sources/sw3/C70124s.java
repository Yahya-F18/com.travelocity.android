package sw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61524m;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;

/* compiled from: JsonElementSerializers.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0012\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lqw3/f;", "encoder", "", "h", "(Lqw3/f;)V", "Lqw3/e;", "decoder", "g", "(Lqw3/e;)V", "Lsw3/h;", "d", "(Lqw3/e;)Lsw3/h;", "Lsw3/t;", "e", "(Lqw3/f;)Lsw3/t;", "Lkotlin/Function0;", "Lpw3/f;", "deferred", PhoneLaunchActivity.TAG, "(Lkotlin/jvm/functions/Function0;)Lpw3/f;", "kotlinx-serialization-json"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sw3.s */
/* loaded from: classes11.dex */
public final class C70124s {

    /* compiled from: JsonElementSerializers.kt */
    @Metadata(m122959d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0016\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"sw3/s$a", "Lpw3/f;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", PhoneLaunchActivity.TAG, "(I)Ljava/lang/String;", "name", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)I", "", "", "g", "(I)Ljava/util/List;", "d", "(I)Lpw3/f;", "", "j", "(I)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Lazy;", "()Lpw3/f;", "original", "i", "()Ljava/lang/String;", "serialName", "Lpw3/m;", "h", "()Lpw3/m;", "kind", "e", "()I", "elementsCount", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw3.s$a */
    public static final class a implements InterfaceC61517f {

        /* renamed from: a, reason: from kotlin metadata */
        public final Lazy original;

        public a(Function0<? extends InterfaceC61517f> function0) {
            this.original = LazyKt__LazyJVMKt.m122956b(function0);
        }

        /* renamed from: a */
        public final InterfaceC61517f m218832a() {
            return (InterfaceC61517f) this.original.getValue();
        }

        @Override // pw3.InterfaceC61517f
        /* renamed from: b */
        public boolean mo192107b() {
            return InterfaceC61517f.a.m192118c(this);
        }

        @Override // pw3.InterfaceC61517f
        /* renamed from: c */
        public int mo192108c(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return m218832a().mo192108c(name);
        }

        @Override // pw3.InterfaceC61517f
        /* renamed from: d */
        public InterfaceC61517f mo192109d(int index) {
            return m218832a().mo192109d(index);
        }

        @Override // pw3.InterfaceC61517f
        /* renamed from: e */
        public int getElementsCount() {
            return m218832a().getElementsCount();
        }

        @Override // pw3.InterfaceC61517f
        /* renamed from: f */
        public String mo192111f(int index) {
            return m218832a().mo192111f(index);
        }

        @Override // pw3.InterfaceC61517f
        /* renamed from: g */
        public List<Annotation> mo192112g(int index) {
            return m218832a().mo192112g(index);
        }

        @Override // pw3.InterfaceC61517f
        public List<Annotation> getAnnotations() {
            return InterfaceC61517f.a.m192116a(this);
        }

        @Override // pw3.InterfaceC61517f
        /* renamed from: h */
        public AbstractC61524m getKind() {
            return m218832a().getKind();
        }

        @Override // pw3.InterfaceC61517f
        /* renamed from: i */
        public String getSerialName() {
            return m218832a().getSerialName();
        }

        @Override // pw3.InterfaceC61517f
        /* renamed from: isInline */
        public boolean getIsInline() {
            return InterfaceC61517f.a.m192117b(this);
        }

        @Override // pw3.InterfaceC61517f
        /* renamed from: j */
        public boolean mo192115j(int index) {
            return m218832a().mo192115j(index);
        }
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC70111h m218827d(@NotNull InterfaceC63335e interfaceC63335e) {
        Intrinsics.checkNotNullParameter(interfaceC63335e, "<this>");
        InterfaceC70111h interfaceC70111h = interfaceC63335e instanceof InterfaceC70111h ? (InterfaceC70111h) interfaceC63335e : null;
        if (interfaceC70111h != null) {
            return interfaceC70111h;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + Reflection.m123839c(interfaceC63335e.getClass()));
    }

    @NotNull
    /* renamed from: e */
    public static final InterfaceC70125t m218828e(@NotNull InterfaceC63336f interfaceC63336f) {
        Intrinsics.checkNotNullParameter(interfaceC63336f, "<this>");
        InterfaceC70125t interfaceC70125t = interfaceC63336f instanceof InterfaceC70125t ? (InterfaceC70125t) interfaceC63336f : null;
        if (interfaceC70125t != null) {
            return interfaceC70125t;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + Reflection.m123839c(interfaceC63336f.getClass()));
    }

    /* renamed from: f */
    public static final InterfaceC61517f m218829f(Function0<? extends InterfaceC61517f> function0) {
        return new a(function0);
    }

    /* renamed from: g */
    public static final void m218830g(InterfaceC63335e interfaceC63335e) {
        m218827d(interfaceC63335e);
    }

    /* renamed from: h */
    public static final void m218831h(InterfaceC63336f interfaceC63336f) {
        m218828e(interfaceC63336f);
    }
}
