package e01;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormFailed.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0001ABI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006B"}, m122960d2 = {"Le01/f;", "Lcom/eg/clickstream/schema_v5/Event;", "Le01/c;", "event", "Le01/g;", "identifiers", "Le01/d;", "experience", "", "Le01/b;", "errorList", "Le01/e;", "form", "Le01/a;", "checkout", "<init>", "(Le01/c;Le01/g;Le01/d;[Le01/b;Le01/e;Le01/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Le01/c;", "getEvent", "()Le01/c;", "setEvent", "(Le01/c;)V", "e", "Le01/g;", "getIdentifiers", "()Le01/g;", "setIdentifiers", "(Le01/g;)V", PhoneLaunchActivity.TAG, "Le01/d;", "getExperience", "()Le01/d;", "setExperience", "(Le01/d;)V", "g", "[Le01/b;", "getErrorList", "()[Le01/b;", "setErrorList", "([Le01/b;)V", "h", "Le01/e;", "getForm", "()Le01/e;", "setForm", "(Le01/e;)V", "i", "Le01/a;", "getCheckout", "()Le01/a;", "setCheckout", "(Le01/a;)V", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e01.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class FormFailed implements Event {

    /* renamed from: k */
    public static final int f83362k = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("identifiers")
    @NotNull
    public Identifiers identifiers;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("error_list")
    public ErrorListItem[] errorList;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("form")
    public Form form;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("checkout")
    public Checkout checkout;

    public FormFailed(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, ErrorListItem[] errorListItemArr, Form form, Checkout checkout) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.identifiers = identifiers;
        this.experience = experience;
        this.errorList = errorListItemArr;
        this.form = form;
        this.checkout = checkout;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormFailed)) {
            return false;
        }
        FormFailed formFailed = (FormFailed) other;
        return Intrinsics.m123810e(this.event, formFailed.event) && Intrinsics.m123810e(this.identifiers, formFailed.identifiers) && Intrinsics.m123810e(this.experience, formFailed.experience) && Intrinsics.m123810e(this.errorList, formFailed.errorList) && Intrinsics.m123810e(this.form, formFailed.form) && Intrinsics.m123810e(this.checkout, formFailed.checkout);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 31;
        ErrorListItem[] errorListItemArr = this.errorList;
        int iHashCode2 = (iHashCode + (errorListItemArr == null ? 0 : Arrays.hashCode(errorListItemArr))) * 31;
        Form form = this.form;
        int iHashCode3 = (iHashCode2 + (form == null ? 0 : form.hashCode())) * 31;
        Checkout checkout = this.checkout;
        return iHashCode3 + (checkout != null ? checkout.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FormFailed(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", errorList=" + Arrays.toString(this.errorList) + ", form=" + this.form + ", checkout=" + this.checkout + ")";
    }
}
