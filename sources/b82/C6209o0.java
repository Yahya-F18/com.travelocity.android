package b82;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import cd3.EnumC7989c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.p063eg.shareduicomponents.identity.common.AbstractC9312v0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import md0.np0;
import org.jetbrains.annotations.NotNull;
import p191dw.RegulationsFooterBlock;
import p251fw.LoginEGDSSheet;
import p251fw.LoginEGDSSheetTypePerViewSize;
import x72.DialogState;

/* compiled from: RegulationFooterSheetProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lb82/o0;", "Lb82/n0;", "Lcom/eg/shareduicomponents/identity/common/v0$b;", "sheetItem", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "<init>", "(Lcom/eg/shareduicomponents/identity/common/v0$b;Ljava/lang/String;)V", "b", "()Lcom/eg/shareduicomponents/identity/common/v0$b;", "Lcd3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcd3/c;", "Lx72/d;", "dialogState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx72/d;)V", "Law3/s0;", "getState", "()Law3/s0;", "getIdentifier", "()Ljava/lang/String;", "Lcom/eg/shareduicomponents/identity/common/v0$b;", "Ljava/lang/String;", "Law3/e0;", "Law3/e0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.o0 */
/* loaded from: classes19.dex */
public final class C6209o0 implements InterfaceC6207n0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC9312v0.SheetItem sheetItem;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String identifier;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<DialogState> dialogState;

    public C6209o0(@NotNull AbstractC9312v0.SheetItem sheetItem, @NotNull String identifier) {
        Intrinsics.checkNotNullParameter(sheetItem, "sheetItem");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.sheetItem = sheetItem;
        this.identifier = identifier;
        this.dialogState = C5629u0.m25784a(new DialogState(false, null, false, 7, null));
    }

    @Override // b82.InterfaceC6206n
    /* renamed from: a */
    public void mo27397a(@NotNull DialogState dialogState) {
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        this.dialogState.setValue(dialogState);
    }

    @Override // b82.InterfaceC6207n0
    @NotNull
    /* renamed from: b, reason: from getter */
    public AbstractC9312v0.SheetItem getSheetItem() {
        return this.sheetItem;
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
        RegulationsFooterBlock.EgdsSheet egdsSheet = this.sheetItem.getEgdsSheet();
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
