package b82;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import cd3.EnumC7989c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import md0.np0;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityLegalConsentPopup;
import p251fw.LoginEGDSSheet;
import p251fw.LoginEGDSSheetTypePerViewSize;
import x72.DialogState;

/* compiled from: EGDSSheetProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lb82/o;", "Lb82/n;", "Lfw/l3;", "identityLegalConsentPopup", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "<init>", "(Lfw/l3;Ljava/lang/String;)V", "Lcd3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcd3/c;", "Lx72/d;", "dialogState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx72/d;)V", "Law3/s0;", "getState", "()Law3/s0;", "getIdentifier", "()Ljava/lang/String;", "Lfw/l3;", "b", "Ljava/lang/String;", "Law3/e0;", "Law3/e0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.o */
/* loaded from: classes19.dex */
public final class C6208o implements InterfaceC6206n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final IdentityLegalConsentPopup identityLegalConsentPopup;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String identifier;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<DialogState> dialogState;

    public C6208o(@NotNull IdentityLegalConsentPopup identityLegalConsentPopup, @NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identityLegalConsentPopup, "identityLegalConsentPopup");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.identityLegalConsentPopup = identityLegalConsentPopup;
        this.identifier = identifier;
        this.dialogState = C5629u0.m25784a(new DialogState(false, null, false, 7, null));
    }

    @Override // b82.InterfaceC6206n
    /* renamed from: a */
    public void mo27397a(@NotNull DialogState dialogState) {
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        this.dialogState.setValue(dialogState);
    }

    @Override // b82.InterfaceC6206n
    @NotNull
    /* renamed from: c */
    public EnumC7989c mo27398c() {
        np0 viewSize;
        LoginEGDSSheet loginEGDSSheet;
        List<LoginEGDSSheet.SheetType> listM83815c;
        LoginEGDSSheet.SheetType sheetType;
        LoginEGDSSheetTypePerViewSize loginEGDSSheetTypePerViewSize;
        IdentityLegalConsentPopup.EgdsSheet egdsSheet = this.identityLegalConsentPopup.getEgdsSheet();
        if (egdsSheet == null || (loginEGDSSheet = egdsSheet.getLoginEGDSSheet()) == null || (listM83815c = loginEGDSSheet.m83815c()) == null || (sheetType = (LoginEGDSSheet.SheetType) CollectionsKt.m123365x0(listM83815c, 0)) == null || (loginEGDSSheetTypePerViewSize = sheetType.getLoginEGDSSheetTypePerViewSize()) == null || (viewSize = loginEGDSSheetTypePerViewSize.getViewSize()) == null) {
            viewSize = np0.f196518i;
        }
        return C6210p.m27400a(viewSize);
    }

    @Override // b82.InterfaceC6206n
    @NotNull
    public String getIdentifier() {
        return this.identifier;
    }

    @Override // b82.InterfaceC6206n
    @NotNull
    public InterfaceC5625s0<DialogState> getState() {
        return this.dialogState;
    }
}
