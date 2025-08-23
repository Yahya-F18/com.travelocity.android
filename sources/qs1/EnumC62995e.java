package qs1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.z20;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ConversationModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lqs1/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.e */
/* loaded from: classes18.dex */
public final class EnumC62995e {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: e */
    public static final EnumC62995e f251326e = new EnumC62995e("READ", 0);

    /* renamed from: f */
    public static final EnumC62995e f251327f = new EnumC62995e("UNREAD", 1);

    /* renamed from: g */
    public static final EnumC62995e f251328g = new EnumC62995e("UNKNOWN", 2);

    /* renamed from: h */
    public static final /* synthetic */ EnumC62995e[] f251329h;

    /* renamed from: i */
    public static final /* synthetic */ EnumEntries f251330i;

    /* compiled from: ConversationModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lqs1/e$a;", "", "<init>", "()V", "Lmd0/z20;", "Lqs1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/z20;)Lqs1/e;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qs1.e$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: ConversationModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: qs1.e$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C90088a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f251331a;

            static {
                int[] iArr = new int[z20.values().length];
                try {
                    iArr[z20.f207376g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[z20.f207377h.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[z20.f207378i.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f251331a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC62995e m196071a(@NotNull z20 z20Var) {
            Intrinsics.checkNotNullParameter(z20Var, "<this>");
            int i14 = C90088a.f251331a[z20Var.ordinal()];
            if (i14 == 1) {
                return EnumC62995e.f251326e;
            }
            if (i14 == 2) {
                return EnumC62995e.f251327f;
            }
            if (i14 == 3) {
                return EnumC62995e.f251328g;
            }
            throw new NoWhenBranchMatchedException();
        }

        public Companion() {
        }
    }

    static {
        EnumC62995e[] enumC62995eArrM196070a = m196070a();
        f251329h = enumC62995eArrM196070a;
        f251330i = EnumEntriesKt.m123683a(enumC62995eArrM196070a);
        INSTANCE = new Companion(null);
    }

    public EnumC62995e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC62995e[] m196070a() {
        return new EnumC62995e[]{f251326e, f251327f, f251328g};
    }

    public static EnumC62995e valueOf(String str) {
        return (EnumC62995e) Enum.valueOf(EnumC62995e.class, str);
    }

    public static EnumC62995e[] values() {
        return (EnumC62995e[]) f251329h.clone();
    }
}
