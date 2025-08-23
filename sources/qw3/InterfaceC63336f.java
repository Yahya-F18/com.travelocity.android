package qw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56356q;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import uw3.AbstractC76757e;

/* compiled from: Encoding.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0013H&¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\"H&¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020\"H&¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020*2\u0006\u0010'\u001a\u00020\"2\u0006\u0010-\u001a\u00020\u0013H\u0016¢\u0006\u0004\b.\u0010/J1\u00103\u001a\u00020\u0002\"\n\b\u0000\u00100*\u0004\u0018\u00010\u00012\f\u00102\u001a\b\u0012\u0004\u0012\u00028\u0000012\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b3\u00104R\u0014\u00108\u001a\u0002058&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, m122960d2 = {"Lqw3/f;", "", "", "D", "()V", "A", "", "value", "h", "(Z)V", "", "e", "(B)V", "", "g", "(S)V", "", "B", "(C)V", "", "p", "(I)V", "", "y", "(J)V", "", "m", "(F)V", "", "u", "(D)V", "", "s", "(Ljava/lang/String;)V", "Lpw3/f;", "enumDescriptor", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "l", "(Lpw3/f;I)V", "descriptor", "n", "(Lpw3/f;)Lqw3/f;", "Lqw3/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpw3/f;)Lqw3/d;", "collectionSize", Defaults.ABLY_VERSION_PARAM, "(Lpw3/f;I)Lqw3/d;", "T", "Lnw3/q;", "serializer", PhoneLaunchActivity.TAG, "(Lnw3/q;Ljava/lang/Object;)V", "Luw3/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Luw3/e;", "serializersModule", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qw3.f */
/* loaded from: classes11.dex */
public interface InterfaceC63336f {
    /* renamed from: A */
    void mo196955A();

    /* renamed from: B */
    void mo196956B(char value);

    /* renamed from: D */
    void mo196958D();

    @NotNull
    /* renamed from: a */
    AbstractC76757e mo196995a();

    @NotNull
    /* renamed from: c */
    InterfaceC63334d mo196965c(@NotNull InterfaceC61517f descriptor);

    /* renamed from: e */
    void mo196966e(byte value);

    /* renamed from: f */
    <T> void mo196967f(@NotNull InterfaceC56356q<? super T> serializer, T value);

    /* renamed from: g */
    void mo196968g(short value);

    /* renamed from: h */
    void mo196969h(boolean value);

    /* renamed from: l */
    void mo196973l(@NotNull InterfaceC61517f enumDescriptor, int index);

    /* renamed from: m */
    void mo196974m(float value);

    @NotNull
    /* renamed from: n */
    InterfaceC63336f mo196975n(@NotNull InterfaceC61517f descriptor);

    /* renamed from: p */
    void mo196977p(int value);

    /* renamed from: s */
    void mo196980s(@NotNull String value);

    /* renamed from: u */
    void mo196982u(double value);

    @NotNull
    /* renamed from: v */
    InterfaceC63334d mo196983v(@NotNull InterfaceC61517f descriptor, int collectionSize);

    /* renamed from: y */
    void mo196986y(long value);

    /* compiled from: Encoding.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qw3.f$a */
    public static final class a {
        @NotNull
        /* renamed from: a */
        public static InterfaceC63334d m196996a(@NotNull InterfaceC63336f interfaceC63336f, @NotNull InterfaceC61517f descriptor, int i14) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return interfaceC63336f.mo196965c(descriptor);
        }

        /* renamed from: c */
        public static <T> void m196998c(@NotNull InterfaceC63336f interfaceC63336f, @NotNull InterfaceC56356q<? super T> serializer, T t14) {
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            if (serializer.getDescriptor().mo192107b()) {
                interfaceC63336f.mo196967f(serializer, t14);
            } else if (t14 == null) {
                interfaceC63336f.mo196955A();
            } else {
                interfaceC63336f.mo196958D();
                interfaceC63336f.mo196967f(serializer, t14);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: d */
        public static <T> void m196999d(@NotNull InterfaceC63336f interfaceC63336f, @NotNull InterfaceC56356q<? super T> serializer, T t14) {
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            serializer.serialize(interfaceC63336f, t14);
        }

        /* renamed from: b */
        public static void m196997b(@NotNull InterfaceC63336f interfaceC63336f) {
        }
    }
}
