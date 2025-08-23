package wp3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CameraMoveStartedReason.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lwp3/a;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "d", "I", "b", "()I", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "i", "j", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wp3.a */
/* loaded from: classes10.dex */
public final class EnumC80147a {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    public static final EnumC80147a f331088f = new EnumC80147a("UNKNOWN", 0, -2);

    /* renamed from: g */
    public static final EnumC80147a f331089g = new EnumC80147a("NO_MOVEMENT_YET", 1, -1);

    /* renamed from: h */
    public static final EnumC80147a f331090h = new EnumC80147a("GESTURE", 2, 1);

    /* renamed from: i */
    public static final EnumC80147a f331091i = new EnumC80147a("API_ANIMATION", 3, 2);

    /* renamed from: j */
    public static final EnumC80147a f331092j = new EnumC80147a("DEVELOPER_ANIMATION", 4, 3);

    /* renamed from: k */
    public static final /* synthetic */ EnumC80147a[] f331093k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f331094l;

    /* renamed from: d, reason: from kotlin metadata */
    public final int value;

    /* compiled from: CameraMoveStartedReason.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lwp3/a$a;", "", "<init>", "()V", "", "value", "Lwp3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Lwp3/a;", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wp3.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC80147a m253227a(int value) {
            EnumC80147a enumC80147a;
            EnumC80147a[] enumC80147aArrValues = EnumC80147a.values();
            int length = enumC80147aArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    enumC80147a = null;
                    break;
                }
                enumC80147a = enumC80147aArrValues[i14];
                if (enumC80147a.getValue() == value) {
                    break;
                }
                i14++;
            }
            return enumC80147a == null ? EnumC80147a.f331088f : enumC80147a;
        }

        public Companion() {
        }
    }

    static {
        EnumC80147a[] enumC80147aArrM253225a = m253225a();
        f331093k = enumC80147aArrM253225a;
        f331094l = EnumEntriesKt.m123683a(enumC80147aArrM253225a);
        INSTANCE = new Companion(null);
    }

    public EnumC80147a(String str, int i14, int i15) {
        this.value = i15;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC80147a[] m253225a() {
        return new EnumC80147a[]{f331088f, f331089g, f331090h, f331091i, f331092j};
    }

    public static EnumC80147a valueOf(String str) {
        return (EnumC80147a) Enum.valueOf(EnumC80147a.class, str);
    }

    public static EnumC80147a[] values() {
        return (EnumC80147a[]) f331093k.clone();
    }

    /* renamed from: b, reason: from getter */
    public final int getValue() {
        return this.value;
    }
}
