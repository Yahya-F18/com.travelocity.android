package p378kc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesIconSwitch;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesIconSwitchImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/xd;", "Lma/a;", "Lkc/wd;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/wd;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/wd;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.xd */
/* loaded from: classes12.dex */
public final class C39995xd implements InterfaceC46460a<AffiliatesIconSwitch> {

    /* renamed from: a */
    @NotNull
    public static final C39995xd f155509a = new C39995xd();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("checked", "checkedAccessibilityLabel", "offAction", "offIcon", "onAction", "onIcon", "uncheckedAccessibilityLabel");

    /* renamed from: c */
    public static final int f155511c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesIconSwitch fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        AffiliatesIconSwitch.OffAction offAction = null;
        AffiliatesIconSwitch.OffIcon offIcon = null;
        AffiliatesIconSwitch.OnAction onAction = null;
        AffiliatesIconSwitch.OnIcon onIcon = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    offAction = (AffiliatesIconSwitch.OffAction) C46463b.m146339c(C40032yd.f155686a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    offIcon = (AffiliatesIconSwitch.OffIcon) C46463b.m146339c(C40069zd.f155873a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    onAction = (AffiliatesIconSwitch.OnAction) C46463b.m146339c(C39149ae.f151818a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    onIcon = (AffiliatesIconSwitch.OnIcon) C46463b.m146339c(C39186be.f151947a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "checked");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "checkedAccessibilityLabel");
                        throw new KotlinNothingValueException();
                    }
                    if (offAction == null) {
                        C46471f.m146418a(reader, "offAction");
                        throw new KotlinNothingValueException();
                    }
                    if (offIcon == null) {
                        C46471f.m146418a(reader, "offIcon");
                        throw new KotlinNothingValueException();
                    }
                    if (onAction == null) {
                        C46471f.m146418a(reader, "onAction");
                        throw new KotlinNothingValueException();
                    }
                    if (onIcon == null) {
                        C46471f.m146418a(reader, "onIcon");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 != null) {
                        return new AffiliatesIconSwitch(zBooleanValue, strFromJson, offAction, offIcon, onAction, onIcon, strFromJson2);
                    }
                    C46471f.m146418a(reader, "uncheckedAccessibilityLabel");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesIconSwitch value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("checked");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getChecked()));
        writer.mo193593r0("checkedAccessibilityLabel");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCheckedAccessibilityLabel());
        writer.mo193593r0("offAction");
        C46463b.m146339c(C40032yd.f155686a, true).toJson(writer, customScalarAdapters, value.getOffAction());
        writer.mo193593r0("offIcon");
        C46463b.m146339c(C40069zd.f155873a, true).toJson(writer, customScalarAdapters, value.getOffIcon());
        writer.mo193593r0("onAction");
        C46463b.m146339c(C39149ae.f151818a, true).toJson(writer, customScalarAdapters, value.getOnAction());
        writer.mo193593r0("onIcon");
        C46463b.m146339c(C39186be.f151947a, true).toJson(writer, customScalarAdapters, value.getOnIcon());
        writer.mo193593r0("uncheckedAccessibilityLabel");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUncheckedAccessibilityLabel());
    }
}
