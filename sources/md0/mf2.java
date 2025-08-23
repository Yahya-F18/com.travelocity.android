package md0;

import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NotificationPreferenceType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/mf2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class mf2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195714f;

    /* renamed from: g */
    public static final mf2 f195715g = new mf2(MFADialogViewModel.EMAIL, 0, MFADialogViewModel.EMAIL);

    /* renamed from: h */
    public static final mf2 f195716h = new mf2("PUSH", 1, "PUSH");

    /* renamed from: i */
    public static final mf2 f195717i = new mf2("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ mf2[] f195718j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f195719k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: NotificationPreferenceType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/mf2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/mf2;", "b", "(Ljava/lang/String;)Lmd0/mf2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.mf2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m153832a() {
            return mf2.f195714f;
        }

        @NotNull
        /* renamed from: b */
        public final mf2 m153833b(@NotNull String rawValue) {
            mf2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<mf2> it = mf2.m153830i().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.getRawValue(), rawValue)) {
                    break;
                }
            }
            mf2 mf2Var = next;
            return mf2Var == null ? mf2.f195717i : mf2Var;
        }

        public Companion() {
        }
    }

    static {
        mf2[] mf2VarArrM153828a = m153828a();
        f195718j = mf2VarArrM153828a;
        f195719k = EnumEntriesKt.m123683a(mf2VarArrM153828a);
        INSTANCE = new Companion(null);
        f195714f = new C46474g0("NotificationPreferenceType", C41063f.m123530q(MFADialogViewModel.EMAIL, "PUSH"));
    }

    public mf2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ mf2[] m153828a() {
        return new mf2[]{f195715g, f195716h, f195717i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<mf2> m153830i() {
        return f195719k;
    }

    public static mf2 valueOf(String str) {
        return (mf2) Enum.valueOf(mf2.class, str);
    }

    public static mf2[] values() {
        return (mf2[]) f195718j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
