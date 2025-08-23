package ur1;

import as1.AbstractC5359b;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19435m;
import com.google.gson.C19437o;
import com.google.gson.InterfaceC19431i;
import com.google.gson.InterfaceC19432j;
import com.google.gson.InterfaceC19438p;
import com.google.gson.InterfaceC19439q;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JsonUtils.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0011\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lur1/a;", "Lcom/google/gson/q;", "Las1/b;", "Lcom/google/gson/j;", "<init>", "()V", "src", "Ljava/lang/reflect/Type;", "typeOfSrc", "Lcom/google/gson/p;", "context", "Lcom/google/gson/k;", "b", "(Las1/b;Ljava/lang/reflect/Type;Lcom/google/gson/p;)Lcom/google/gson/k;", TypeaheadConstants.RESPONSE_FORMAT, "typeOfT", "Lcom/google/gson/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/gson/k;Ljava/lang/reflect/Type;Lcom/google/gson/i;)Las1/b;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ur1.a */
/* loaded from: classes18.dex */
public final class C76254a implements InterfaceC19439q<AbstractC5359b>, InterfaceC19432j<AbstractC5359b> {
    @Override // com.google.gson.InterfaceC19432j
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC5359b deserialize(AbstractC19433k json, Type typeOfT, InterfaceC19431i context) {
        AbstractC19433k abstractC19433kM53965D;
        C19437o c19437oM53968G;
        C19435m c19435mM53956k = json != null ? json.m53956k() : null;
        if (Intrinsics.m123810e((c19435mM53956k == null || (c19437oM53968G = c19435mM53956k.m53968G("rawValue")) == null) ? null : c19437oM53968G.mo53949o(), MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK)) {
            String strMo53949o = c19435mM53956k.m53968G(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME).mo53949o();
            Intrinsics.checkNotNullExpressionValue(strMo53949o, "getAsString(...)");
            return new AbstractC5359b.a(strMo53949o);
        }
        String strMo53949o2 = (c19435mM53956k == null || (abstractC19433kM53965D = c19435mM53956k.m53965D("event")) == null) ? null : abstractC19433kM53965D.mo53949o();
        if (strMo53949o2 == null) {
            strMo53949o2 = "";
        }
        return new AbstractC5359b.b(strMo53949o2, null);
    }

    @Override // com.google.gson.InterfaceC19439q
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC19433k serialize(AbstractC5359b src, Type typeOfSrc, InterfaceC19438p context) {
        C19435m c19435m = new C19435m();
        c19435m.m53962A(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, src != null ? src.getLinkName() : null);
        c19435m.m53962A("rawValue", src != null ? src.getRawValue() : null);
        if (src instanceof AbstractC5359b.b) {
            c19435m.m53962A("event", ((AbstractC5359b.b) src).getEvent());
        }
        return c19435m;
    }
}
