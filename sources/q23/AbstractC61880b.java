package q23;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C4702h;
import com.egcomponents.C9494R;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.views.EGDSButton;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import j23.AbstractC36062d;
import j23.InterfaceC36074p;
import kotlin.C7538e;
import kotlin.InterfaceC7546k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGButtonViewHolderFactory.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\b\u0004\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0004\u0012\u0013\u0014\u0015¨\u0006\u0016"}, m122960d2 = {"Lq23/b;", "Lj23/p;", "Lq23/a;", "", "resId", "<init>", "(I)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/h$f;", "Lj23/d;", "diffCallback", "b", "(Landroid/view/ViewGroup;Landroidx/recyclerview/widget/h$f;)Lq23/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getResId", "()I", "Lq23/e;", "Lq23/f;", "Lq23/g;", "Lq23/h;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q23.b */
/* loaded from: classes3.dex */
public abstract class AbstractC61880b implements InterfaceC36074p<C61879a> {

    /* renamed from: a, reason: from kotlin metadata */
    public final int resId;

    public /* synthetic */ AbstractC61880b(int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14);
    }

    @Override // j23.InterfaceC36074p
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C61879a mo624a(@NotNull ViewGroup parent, @NotNull C4702h.f<AbstractC36062d<?>> diffCallback) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        View viewM31531a = InterfaceC7546k.a.m31531a(C7538e.f38854a, this.resId, parent, false, 4, null);
        EGDSButton eGDSButton = (EGDSButton) viewM31531a.findViewById(C9494R.id.button);
        Intrinsics.m123812g(eGDSButton);
        return new C61879a(viewM31531a, eGDSButton);
    }

    public AbstractC61880b(int i14) {
        this.resId = i14;
    }
}
