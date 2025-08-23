package ip1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import jm1.ValidationError;
import jp1.AbstractC37731e;
import jp1.C37734h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kp1.InterfaceC41421c0;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormInput;

/* compiled from: SmartFormInputElement.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BS\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n0\b0\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR(\u0010%\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0016\u0010\u001f\u0012\u0004\b$\u0010\u0017\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001f¨\u0006("}, m122960d2 = {"Lip1/c;", "Lkp1/c0;", "Lip1/a;", "Ljp1/h;", "smartFormFieldFactory", "Lgk/b0;", "data", "Law3/s0;", "", "", "", "inputValueFlow", "", "isPositiveValidationEnabled", "Lkotlin/Function1;", "", "autoFillMultiRoomFields", "<init>", "(Ljp1/h;Lgk/b0;Law3/s0;ZLkotlin/jvm/functions/Function1;)V", "Ljm1/b2;", "validate", "()Ljava/util/List;", "b", "()V", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Ljp1/e;", "Ljp1/e;", "field", "Z", "getHasError", "()Z", "setHasError", "(Z)V", "getHasError$annotations", "hasError", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "isVisible", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ip1.c */
/* loaded from: classes18.dex */
public final class C35295c implements InterfaceC41421c0, InterfaceC35293a {

    /* renamed from: a, reason: from kotlin metadata */
    public AbstractC37731e field;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean hasError;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean isVisible;

    public C35295c(@NotNull C37734h smartFormFieldFactory, @NotNull SmartFormInput data, @NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow, boolean z14, @NotNull Function1<? super String, Unit> autoFillMultiRoomFields) {
        Intrinsics.checkNotNullParameter(smartFormFieldFactory, "smartFormFieldFactory");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Intrinsics.checkNotNullParameter(autoFillMultiRoomFields, "autoFillMultiRoomFields");
        this.field = smartFormFieldFactory.m112960g(data, inputValueFlow, z14, autoFillMultiRoomFields);
        this.isVisible = data.getIsVisible();
    }

    @Override // kp1.InterfaceC41421c0, ip1.InterfaceC35293a
    /* renamed from: a */
    public void mo105511a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC37731e abstractC37731e;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(1689831014);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1689831014, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.element.SmartFormInputElement.Content (SmartFormInputElement.kt:54)");
        }
        if (this.isVisible && (abstractC37731e = this.field) != null) {
            abstractC37731e.mo112930b(modifier, interfaceC3048a, i14 & 14);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // kp1.InterfaceC41421c0
    /* renamed from: b */
    public void mo105515b() {
        AbstractC37731e abstractC37731e = this.field;
        if (abstractC37731e != null) {
            abstractC37731e.mo112936c();
        }
    }

    @Override // kp1.InterfaceC41421c0
    @NotNull
    public List<ValidationError> validate() {
        ArrayList arrayList = new ArrayList();
        AbstractC37731e abstractC37731e = this.field;
        if (abstractC37731e != null) {
            abstractC37731e.mo112952u(true);
            this.hasError = abstractC37731e.m112940g();
            if (abstractC37731e.m112940g()) {
                arrayList.add(new ValidationError(abstractC37731e.getInputId(), abstractC37731e.m112944k()));
            }
        }
        return arrayList;
    }
}
