package cw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84141x2;

/* compiled from: ThreadContext.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R$\u0010\u0016\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lcw3/n0;", "", "Lkotlin/coroutines/CoroutineContext;", "context", "", "n", "<init>", "(Lkotlin/coroutines/CoroutineContext;I)V", "Lxv3/x2;", ModuleResponse.JSON_PROPERTY_ELEMENT, "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxv3/x2;Ljava/lang/Object;)V", "b", "(Lkotlin/coroutines/CoroutineContext;)V", "Lkotlin/coroutines/CoroutineContext;", "", "[Ljava/lang/Object;", "values", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "[Lxv3/x2;", "elements", "d", "I", "i", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cw3.n0 */
/* loaded from: classes11.dex */
public final class C20897n0 {

    /* renamed from: a, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final CoroutineContext context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Object[] values;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84141x2<Object>[] elements;

    /* renamed from: d, reason: from kotlin metadata */
    public int i;

    public C20897n0(@NotNull CoroutineContext coroutineContext, int i14) {
        this.context = coroutineContext;
        this.values = new Object[i14];
        this.elements = new InterfaceC84141x2[i14];
    }

    /* renamed from: a */
    public final void m61136a(@NotNull InterfaceC84141x2<?> element, Object value) {
        Object[] objArr = this.values;
        int i14 = this.i;
        objArr[i14] = value;
        InterfaceC84141x2<Object>[] interfaceC84141x2Arr = this.elements;
        this.i = i14 + 1;
        Intrinsics.m123813h(element, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        interfaceC84141x2Arr[i14] = element;
    }

    /* renamed from: b */
    public final void m61137b(@NotNull CoroutineContext context) {
        int length = this.elements.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i14 = length - 1;
            InterfaceC84141x2<Object> interfaceC84141x2 = this.elements[length];
            Intrinsics.m123812g(interfaceC84141x2);
            interfaceC84141x2.m264758z(context, this.values[length]);
            if (i14 < 0) {
                return;
            } else {
                length = i14;
            }
        }
    }
}
