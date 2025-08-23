package j23;

import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC4708n;
import androidx.recyclerview.widget.C4702h;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.List;
import kotlin.C7542g;
import kotlin.C7543h;
import kotlin.InterfaceC7554s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGComponentsRecyclerViewAdapter.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0017\u0018\u00002\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0001B'\u0012\u0012\b\u0002\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\u00020\u000b2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001b\u001a\u00020\u000b2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010 \u001a\u00020\u000b2\u0010\u0010\u001e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u001d2\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!R\u001e\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\"R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010$R\"\u0010,\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b'\u0010+¨\u0006-"}, m122960d2 = {"Lj23/l;", "Landroidx/recyclerview/widget/n;", "Lj23/d;", "Lj23/o;", "Landroidx/recyclerview/widget/h$f;", "diffCallback", "Lc53/s;", "onBindEGCItemListener", "<init>", "(Landroidx/recyclerview/widget/h$f;Lc53/s;)V", "Lkotlin/Function0;", "", "callback", "h", "(Lkotlin/jvm/functions/Function0;)V", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "viewType", "e", "(Landroid/view/ViewGroup;I)Lj23/o;", "holder", "d", "(Lj23/o;I)V", PhoneLaunchActivity.TAG, "(Lj23/o;)V", "", "previousList", "currentList", "onCurrentListChanged", "(Ljava/util/List;Ljava/util/List;)V", "Landroidx/recyclerview/widget/h$f;", "Lc53/s;", "Lkotlin/jvm/functions/Function0;", "listChangedCallback", "", "g", "Z", "b", "()Z", "(Z)V", "isFirstLoad", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j23.l */
/* loaded from: classes3.dex */
public class C36070l extends AbstractC4708n<AbstractC36062d<?>, AbstractC36073o<?>> {

    /* renamed from: h */
    public static final int f138343h = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C4702h.f<AbstractC36062d<?>> diffCallback;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC7554s onBindEGCItemListener;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> listChangedCallback;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean isFirstLoad;

    /* JADX WARN: Multi-variable type inference failed */
    public C36070l() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: c */
    public static final Unit m107942c() {
        return Unit.f159932a;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsFirstLoad() {
        return this.isFirstLoad;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull AbstractC36073o<?> holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AbstractC36062d<?> item = getItem(position);
        Intrinsics.m123812g(item);
        holder.m107948a(item);
        InterfaceC7554s interfaceC7554s = this.onBindEGCItemListener;
        if (interfaceC7554s != null) {
            interfaceC7554s.onBind(item, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC36073o<?> onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return C36060b.f138185a.mo107862a(C7543h.f38867a.m31526a(viewType)).mo624a(parent, this.diffCallback);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(@NotNull AbstractC36073o<?> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onViewRecycled();
    }

    /* renamed from: g */
    public final void m107946g(boolean z14) {
        this.isFirstLoad = z14;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemViewType(int position) {
        return getItem(position).getId();
    }

    /* renamed from: h */
    public final void m107947h(@NotNull Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.listChangedCallback = callback;
    }

    @Override // androidx.recyclerview.widget.AbstractC4708n
    public void onCurrentListChanged(@NotNull List<AbstractC36062d<?>> previousList, @NotNull List<AbstractC36062d<?>> currentList) {
        Intrinsics.checkNotNullParameter(previousList, "previousList");
        Intrinsics.checkNotNullParameter(currentList, "currentList");
        super.onCurrentListChanged(previousList, currentList);
        this.listChangedCallback.invoke();
    }

    public /* synthetic */ C36070l(C4702h.f fVar, InterfaceC7554s interfaceC7554s, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C7542g.f38866a : fVar, (i14 & 2) != 0 ? null : interfaceC7554s);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36070l(@NotNull C4702h.f<AbstractC36062d<?>> diffCallback, InterfaceC7554s interfaceC7554s) {
        super(diffCallback);
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        this.diffCallback = diffCallback;
        this.onBindEGCItemListener = interfaceC7554s;
        this.listChangedCallback = new Function0() { // from class: j23.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C36070l.m107942c();
            }
        };
        this.isFirstLoad = true;
    }
}
