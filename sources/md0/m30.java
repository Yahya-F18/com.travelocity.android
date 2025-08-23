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
/* compiled from: CommunicationChannel.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/m30;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class m30 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195465f;

    /* renamed from: g */
    public static final m30 f195466g = new m30(MFADialogViewModel.EMAIL, 0, MFADialogViewModel.EMAIL);

    /* renamed from: h */
    public static final m30 f195467h = new m30("PUSH", 1, "PUSH");

    /* renamed from: i */
    public static final m30 f195468i = new m30("SMS", 2, "SMS");

    /* renamed from: j */
    public static final m30 f195469j = new m30("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ m30[] f195470k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f195471l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: CommunicationChannel.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/m30$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/m30;", "b", "(Ljava/lang/String;)Lmd0/m30;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.m30$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m153636a() {
            return m30.f195465f;
        }

        @NotNull
        /* renamed from: b */
        public final m30 m153637b(@NotNull String rawValue) {
            m30 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<m30> it = m30.m153634i().iterator();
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
            m30 m30Var = next;
            return m30Var == null ? m30.f195469j : m30Var;
        }

        public Companion() {
        }
    }

    static {
        m30[] m30VarArrM153632a = m153632a();
        f195470k = m30VarArrM153632a;
        f195471l = EnumEntriesKt.m123683a(m30VarArrM153632a);
        INSTANCE = new Companion(null);
        f195465f = new C46474g0("CommunicationChannel", C41063f.m123530q(MFADialogViewModel.EMAIL, "PUSH", "SMS"));
    }

    public m30(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ m30[] m153632a() {
        return new m30[]{f195466g, f195467h, f195468i, f195469j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<m30> m153634i() {
        return f195471l;
    }

    public static m30 valueOf(String str) {
        return (m30) Enum.valueOf(m30.class, str);
    }

    public static m30[] values() {
        return (m30[]) f195470k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
