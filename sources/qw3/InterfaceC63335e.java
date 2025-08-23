package qw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nw3.InterfaceC56341c;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import uw3.AbstractC76757e;

/* compiled from: Decoding.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H'¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!H&¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020!H&¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020!H&¢\u0006\u0004\b)\u0010*J)\u0010.\u001a\u00028\u0000\"\n\b\u0000\u0010+*\u0004\u0018\u00010\u00012\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0016¢\u0006\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, m122960d2 = {"Lqw3/e;", "", "", "F", "()Z", "", "e", "()Ljava/lang/Void;", "C", "", "H", "()B", "", "l", "()S", "", "n", "()C", "", "y", "()I", "", "h", "()J", "", "A", "()F", "", "m", "()D", "", "p", "()Ljava/lang/String;", "Lpw3/f;", "enumDescriptor", "j", "(Lpw3/f;)I", "descriptor", "D", "(Lpw3/f;)Lqw3/e;", "Lqw3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpw3/f;)Lqw3/c;", "T", "Lnw3/c;", "deserializer", "o", "(Lnw3/c;)Ljava/lang/Object;", "Luw3/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Luw3/e;", "serializersModule", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qw3.e */
/* loaded from: classes11.dex */
public interface InterfaceC63335e {

    /* compiled from: Decoding.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qw3.e$a */
    public static final class a {
        /* renamed from: a */
        public static <T> T m196994a(@NotNull InterfaceC63335e interfaceC63335e, @NotNull InterfaceC56341c<? extends T> deserializer) {
            Intrinsics.checkNotNullParameter(deserializer, "deserializer");
            return deserializer.deserialize(interfaceC63335e);
        }
    }

    /* renamed from: A */
    float mo196923A();

    /* renamed from: C */
    boolean mo196925C();

    @NotNull
    /* renamed from: D */
    InterfaceC63335e mo196926D(@NotNull InterfaceC61517f descriptor);

    /* renamed from: F */
    boolean mo196927F();

    /* renamed from: H */
    byte mo196929H();

    @NotNull
    /* renamed from: a */
    AbstractC76757e mo196989a();

    @NotNull
    /* renamed from: c */
    InterfaceC63333c mo196933c(@NotNull InterfaceC61517f descriptor);

    /* renamed from: e */
    Void mo196934e();

    /* renamed from: h */
    long mo196937h();

    /* renamed from: j */
    int mo196939j(@NotNull InterfaceC61517f enumDescriptor);

    /* renamed from: l */
    short mo196941l();

    /* renamed from: m */
    double mo196942m();

    /* renamed from: n */
    char mo196943n();

    /* renamed from: o */
    <T> T mo196944o(@NotNull InterfaceC56341c<? extends T> deserializer);

    @NotNull
    /* renamed from: p */
    String mo196945p();

    /* renamed from: y */
    int mo196953y();
}
