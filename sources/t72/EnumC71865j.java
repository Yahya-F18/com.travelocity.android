package t72;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ArkoseService.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lt72/j;", "", "", "eventName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t72.j */
/* loaded from: classes19.dex */
public final class EnumC71865j {

    /* renamed from: e */
    public static final EnumC71865j f288066e = new EnumC71865j("Ready", 0, "UniversalLoginArkoseOnReadyEvent");

    /* renamed from: f */
    public static final EnumC71865j f288067f = new EnumC71865j("Shown", 1, "UniversalLoginArkoseOnShownEvent");

    /* renamed from: g */
    public static final EnumC71865j f288068g = new EnumC71865j("Completed", 2, "UniversalLoginArkoseOnCompletedEvent");

    /* renamed from: h */
    public static final EnumC71865j f288069h = new EnumC71865j("TokenParsingError", 3, "UniversalLoginArkoseTokenParsingErrorEvent");

    /* renamed from: i */
    public static final EnumC71865j f288070i = new EnumC71865j("Failure", 4, "UniversalLoginArkoseOnFailedEvent");

    /* renamed from: j */
    public static final EnumC71865j f288071j = new EnumC71865j("Error", 5, "UniversalLoginArkoseOnErrorEvent");

    /* renamed from: k */
    public static final /* synthetic */ EnumC71865j[] f288072k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f288073l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String eventName;

    static {
        EnumC71865j[] enumC71865jArrM224268a = m224268a();
        f288072k = enumC71865jArrM224268a;
        f288073l = EnumEntriesKt.m123683a(enumC71865jArrM224268a);
    }

    public EnumC71865j(String str, int i14, String str2) {
        this.eventName = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC71865j[] m224268a() {
        return new EnumC71865j[]{f288066e, f288067f, f288068g, f288069h, f288070i, f288071j};
    }

    public static EnumC71865j valueOf(String str) {
        return (EnumC71865j) Enum.valueOf(EnumC71865j.class, str);
    }

    public static EnumC71865j[] values() {
        return (EnumC71865j[]) f288072k.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }
}
