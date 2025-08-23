package p390ku;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechActionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lku/q;", "Lma/a;", "Lku/p;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lku/p;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lku/p;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.q */
/* loaded from: classes15.dex */
public final class C42044q implements InterfaceC46460a<InsurtechActionFragment> {

    /* renamed from: a */
    @NotNull
    public static final C42044q f166887a = new C42044q();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", Constants.HOTEL_FILTER_ACCESSIBILITY);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechActionFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        InsurtechUpdateProductSelectionAction insurtechUpdateProductSelectionActionM132471a;
        UpfunnelInsurtechSetResidencyAction upfunnelInsurtechSetResidencyActionM131976a;
        InsurtechResourceLinkActionFragment insurtechResourceLinkActionFragmentM132017a;
        InsurtechUpdateOfferAction insurtechUpdateOfferActionM132319a;
        InsurtechSetResidencyAction insurtechSetResidencyActionFromJson;
        InsurtechCheckboxAction insurtechCheckboxActionFromJson;
        InsurtechGenericAction insurtechGenericActionM132484a;
        InsurtechCompletePurchaseAction insurtechCompletePurchaseActionFromJson;
        InsurtechProductSelectAction insurtechProductSelectActionFromJson;
        InsurtechExperinceDialogTriggerAction insurtechExperinceDialogTriggerActionM132328a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        InsurtechNavigateNextViewAction insurtechNavigateNextViewActionM131879a = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    break;
                }
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechUpdateProductSelectionAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechUpdateProductSelectionActionM132471a = C42043pb.f166885a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechUpdateProductSelectionActionM132471a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechSetResidencyAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            upfunnelInsurtechSetResidencyActionM131976a = C41909fc.f166390a.fromJson(reader, customScalarAdapters);
        } else {
            upfunnelInsurtechSetResidencyActionM131976a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechResourceLinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechResourceLinkActionFragmentM132017a = C41918g7.f166431a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechResourceLinkActionFragmentM132017a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechUpdateOfferAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechUpdateOfferActionM132319a = C42004mb.f166733a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechUpdateOfferActionM132319a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechSetResidencyAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechSetResidencyActionFromJson = C41919g8.f166433a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechSetResidencyActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechCheckboxAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechCheckboxActionFromJson = C41842b1.f166141a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechCheckboxActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechGenericAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechGenericActionM132484a = C42047q2.f166898a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechGenericActionM132484a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechCompletePurchaseAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechCompletePurchaseActionFromJson = C41898f1.f166355a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechCompletePurchaseActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechProductSelectAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechProductSelectActionFromJson = C42128w5.f167161a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechProductSelectActionFromJson = null;
        }
        String str = strFromJson2;
        if (C46487n.m146445c(C46487n.m146453k("InsurtechDialogTriggerAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechExperinceDialogTriggerActionM132328a = C42008n2.f166742a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechExperinceDialogTriggerActionM132328a = null;
        }
        InsurtechUpdateProductSelectionAction insurtechUpdateProductSelectionAction = insurtechUpdateProductSelectionActionM132471a;
        if (C46487n.m146445c(C46487n.m146453k("InsurtechNavigateNextViewAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechNavigateNextViewActionM131879a = C41887e4.f166293a.fromJson(reader, customScalarAdapters);
        }
        return new InsurtechActionFragment(strFromJson, str, insurtechUpdateProductSelectionAction, upfunnelInsurtechSetResidencyActionM131976a, insurtechResourceLinkActionFragmentM132017a, insurtechUpdateOfferActionM132319a, insurtechSetResidencyActionFromJson, insurtechCheckboxActionFromJson, insurtechGenericActionM132484a, insurtechCompletePurchaseActionFromJson, insurtechProductSelectActionFromJson, insurtechExperinceDialogTriggerActionM132328a, insurtechNavigateNextViewActionM131879a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechActionFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        if (value.getInsurtechUpdateProductSelectionAction() != null) {
            C42043pb.f166885a.toJson(writer, customScalarAdapters, value.getInsurtechUpdateProductSelectionAction());
        }
        if (value.getUpfunnelInsurtechSetResidencyAction() != null) {
            C41909fc.f166390a.toJson(writer, customScalarAdapters, value.getUpfunnelInsurtechSetResidencyAction());
        }
        if (value.getInsurtechResourceLinkActionFragment() != null) {
            C41918g7.f166431a.toJson(writer, customScalarAdapters, value.getInsurtechResourceLinkActionFragment());
        }
        if (value.getInsurtechUpdateOfferAction() != null) {
            C42004mb.f166733a.toJson(writer, customScalarAdapters, value.getInsurtechUpdateOfferAction());
        }
        if (value.getInsurtechSetResidencyAction() != null) {
            C41919g8.f166433a.toJson(writer, customScalarAdapters, value.getInsurtechSetResidencyAction());
        }
        if (value.getInsurtechCheckboxAction() != null) {
            C41842b1.f166141a.toJson(writer, customScalarAdapters, value.getInsurtechCheckboxAction());
        }
        if (value.getInsurtechGenericAction() != null) {
            C42047q2.f166898a.toJson(writer, customScalarAdapters, value.getInsurtechGenericAction());
        }
        if (value.getInsurtechCompletePurchaseAction() != null) {
            C41898f1.f166355a.toJson(writer, customScalarAdapters, value.getInsurtechCompletePurchaseAction());
        }
        if (value.getInsurtechProductSelectAction() != null) {
            C42128w5.f167161a.toJson(writer, customScalarAdapters, value.getInsurtechProductSelectAction());
        }
        if (value.getInsurtechExperinceDialogTriggerAction() != null) {
            C42008n2.f166742a.toJson(writer, customScalarAdapters, value.getInsurtechExperinceDialogTriggerAction());
        }
        if (value.getInsurtechNavigateNextViewAction() != null) {
            C41887e4.f166293a.toJson(writer, customScalarAdapters, value.getInsurtechNavigateNextViewAction());
        }
    }
}
