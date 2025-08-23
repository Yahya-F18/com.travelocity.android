package j01;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormFieldValidationFailed.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0001ABI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006B"}, m122960d2 = {"Lj01/f;", "Lcom/eg/clickstream/schema_v5/Event;", "Lj01/c;", "event", "Lj01/g;", "identifiers", "Lj01/d;", "experience", "Lj01/e;", "form", "", "Lj01/b;", "errorList", "Lj01/a;", "checkout", "<init>", "(Lj01/c;Lj01/g;Lj01/d;Lj01/e;[Lj01/b;Lj01/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lj01/c;", "getEvent", "()Lj01/c;", "setEvent", "(Lj01/c;)V", "e", "Lj01/g;", "getIdentifiers", "()Lj01/g;", "setIdentifiers", "(Lj01/g;)V", PhoneLaunchActivity.TAG, "Lj01/d;", "getExperience", "()Lj01/d;", "setExperience", "(Lj01/d;)V", "g", "Lj01/e;", "getForm", "()Lj01/e;", "setForm", "(Lj01/e;)V", "h", "[Lj01/b;", "getErrorList", "()[Lj01/b;", "setErrorList", "([Lj01/b;)V", "i", "Lj01/a;", "getCheckout", "()Lj01/a;", "setCheckout", "(Lj01/a;)V", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j01.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class FormFieldValidationFailed implements Event {

    /* renamed from: k */
    public static final int f137372k = 8;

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
    @InterfaceC55851c("form")
    public Form form;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("error_list")
    public ErrorListItem[] errorList;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("checkout")
    public Checkout checkout;

    public FormFieldValidationFailed(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, Form form, ErrorListItem[] errorListItemArr, Checkout checkout) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.identifiers = identifiers;
        this.experience = experience;
        this.form = form;
        this.errorList = errorListItemArr;
        this.checkout = checkout;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormFieldValidationFailed)) {
            return false;
        }
        FormFieldValidationFailed formFieldValidationFailed = (FormFieldValidationFailed) other;
        return Intrinsics.m123810e(this.event, formFieldValidationFailed.event) && Intrinsics.m123810e(this.identifiers, formFieldValidationFailed.identifiers) && Intrinsics.m123810e(this.experience, formFieldValidationFailed.experience) && Intrinsics.m123810e(this.form, formFieldValidationFailed.form) && Intrinsics.m123810e(this.errorList, formFieldValidationFailed.errorList) && Intrinsics.m123810e(this.checkout, formFieldValidationFailed.checkout);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 31;
        Form form = this.form;
        int iHashCode2 = (iHashCode + (form == null ? 0 : form.hashCode())) * 31;
        ErrorListItem[] errorListItemArr = this.errorList;
        int iHashCode3 = (iHashCode2 + (errorListItemArr == null ? 0 : Arrays.hashCode(errorListItemArr))) * 31;
        Checkout checkout = this.checkout;
        return iHashCode3 + (checkout != null ? checkout.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FormFieldValidationFailed(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", form=" + this.form + ", errorList=" + Arrays.toString(this.errorList) + ", checkout=" + this.checkout + ")";
    }
}
