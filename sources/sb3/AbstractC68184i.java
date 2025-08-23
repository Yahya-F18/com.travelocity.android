package sb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSInputViewModel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0016\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014\"\u0004\b\u0015\u0010\tR\"\u0010\u001a\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001c\u0010\u001c\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u001b\u0010\tR$\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\tR$\u0010 \u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\tR\u0011\u0010#\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010%\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b$\u0010\u000e¨\u0006&"}, m122960d2 = {"Lsb3/i;", "", "<init>", "()V", "", "i", "", "error", "k", "(Ljava/lang/String;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PhoneLaunchActivity.TAG, "()Z", "j", "(Z)V", "isEditable", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "l", "errorMessage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "o", "isRequiredField", "m", PillElement.JSON_PROPERTY_LABEL, "value", "e", "p", "placeholder", "d", "n", "hasErrorMessage", "g", "isInErrorState", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: sb3.i */
/* loaded from: classes7.dex */
public abstract class AbstractC68184i {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean isEditable = true;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String errorMessage = "";

    /* renamed from: c, reason: from kotlin metadata */
    public boolean isRequiredField;

    @NotNull
    /* renamed from: a */
    public abstract String mo213932a();

    /* renamed from: b */
    public final boolean m213933b() {
        return mo213932a().length() > 0;
    }

    @NotNull
    /* renamed from: c */
    public abstract String mo213934c();

    /* renamed from: d */
    public abstract String mo213935d();

    /* renamed from: e */
    public abstract String mo213936e();

    /* renamed from: f */
    public abstract boolean mo213937f();

    /* renamed from: g */
    public final boolean m213938g() {
        return m213933b();
    }

    /* renamed from: h, reason: from getter */
    public boolean getIsRequiredField() {
        return this.isRequiredField;
    }

    /* renamed from: i */
    public final void m213940i() {
        mo213943l("");
    }

    /* renamed from: j */
    public abstract void mo213941j(boolean z14);

    /* renamed from: k */
    public final void m213942k(@NotNull String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        mo213943l(error);
    }

    /* renamed from: l */
    public abstract void mo213943l(@NotNull String str);

    /* renamed from: m */
    public abstract void mo213944m(@NotNull String str);

    /* renamed from: n */
    public abstract void mo213945n(String str);

    /* renamed from: o */
    public void m213946o(boolean z14) {
        this.isRequiredField = z14;
    }

    /* renamed from: p */
    public abstract void mo213947p(String str);
}
