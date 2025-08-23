package p003a1;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AutofillUtils.android.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"La1/f;", "", "<init>", "()V", "Landroid/view/ViewStructure;", "structure", "Landroid/view/autofill/AutofillId;", LocalState.JSON_PROPERTY_PARENT, "", "virtualId", "", "g", "(Landroid/view/ViewStructure;Landroid/view/autofill/AutofillId;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/ViewStructure;)Landroid/view/autofill/AutofillId;", "type", "h", "(Landroid/view/ViewStructure;I)V", "", "", "hints", PhoneLaunchActivity.TAG, "(Landroid/view/ViewStructure;[Ljava/lang/String;)V", "Landroid/view/autofill/AutofillValue;", "value", "", "d", "(Landroid/view/autofill/AutofillValue;)Z", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "", "i", "(Landroid/view/autofill/AutofillValue;)Ljava/lang/CharSequence;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: a1.f */
/* loaded from: classes.dex */
public final class C0097f {

    /* renamed from: a */
    @NotNull
    public static final C0097f f404a = new C0097f();

    /* renamed from: a */
    public final AutofillId m269a(@NotNull ViewStructure structure) {
        return structure.getAutofillId();
    }

    /* renamed from: b */
    public final boolean m270b(@NotNull AutofillValue value) {
        return value.isDate();
    }

    /* renamed from: c */
    public final boolean m271c(@NotNull AutofillValue value) {
        return value.isList();
    }

    /* renamed from: d */
    public final boolean m272d(@NotNull AutofillValue value) {
        return value.isText();
    }

    /* renamed from: e */
    public final boolean m273e(@NotNull AutofillValue value) {
        return value.isToggle();
    }

    /* renamed from: f */
    public final void m274f(@NotNull ViewStructure structure, @NotNull String[] hints) {
        structure.setAutofillHints(hints);
    }

    /* renamed from: g */
    public final void m275g(@NotNull ViewStructure structure, @NotNull AutofillId parent, int virtualId) {
        structure.setAutofillId(parent, virtualId);
    }

    /* renamed from: h */
    public final void m276h(@NotNull ViewStructure structure, int type) {
        structure.setAutofillType(type);
    }

    @NotNull
    /* renamed from: i */
    public final CharSequence m277i(@NotNull AutofillValue value) {
        return value.getTextValue();
    }
}
