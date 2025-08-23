package ip1;

import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import java.util.Map;
import jp1.C37734h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p268gk.SmartFormInput;

/* compiled from: SmartFormFieldSetElementFactory.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u00012\u001e\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000f0\u000e0\r¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0014\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lip1/b;", "", "Ljp1/h;", "smartFormFieldFactory", "", "isPositiveValidationEnabled", "Lkotlin/Function1;", "", "", "autoFillMultiRoomFields", "<init>", "(Ljp1/h;ZLkotlin/jvm/functions/Function1;)V", "data", "Law3/s0;", "", "", "inputValueFlow", "Lip1/a;", "b", "(Ljava/lang/Object;Law3/s0;)Lip1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljp1/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljp1/h;", "Z", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ip1.b */
/* loaded from: classes18.dex */
public final class C35294b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C37734h smartFormFieldFactory;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isPositiveValidationEnabled;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> autoFillMultiRoomFields;

    /* JADX WARN: Multi-variable type inference failed */
    public C35294b(@NotNull C37734h smartFormFieldFactory, boolean z14, @NotNull Function1<? super String, Unit> autoFillMultiRoomFields) {
        Intrinsics.checkNotNullParameter(smartFormFieldFactory, "smartFormFieldFactory");
        Intrinsics.checkNotNullParameter(autoFillMultiRoomFields, "autoFillMultiRoomFields");
        this.smartFormFieldFactory = smartFormFieldFactory;
        this.isPositiveValidationEnabled = z14;
        this.autoFillMultiRoomFields = autoFillMultiRoomFields;
    }

    @NotNull
    /* renamed from: a */
    public final Function1<String, Unit> m105512a() {
        return this.autoFillMultiRoomFields;
    }

    /* renamed from: b */
    public final InterfaceC35293a m105513b(Object data, @NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow) {
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        if (data instanceof SmartFormInput) {
            return new C35295c(this.smartFormFieldFactory, (SmartFormInput) data, inputValueFlow, this.isPositiveValidationEnabled, this.autoFillMultiRoomFields);
        }
        return null;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final C37734h getSmartFormFieldFactory() {
        return this.smartFormFieldFactory;
    }
}
