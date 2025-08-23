package androidx.compose.foundation.text.input.internal;

import android.content.ClipDescription;
import android.view.DragEvent;
import androidx.compose.p019ui.platform.C3486k;
import androidx.compose.p019ui.platform.C3550y0;
import androidx.compose.p019ui.platform.C3554z0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p050c1.C7329b;
import p050c1.C7333f;
import p050c1.C7336i;
import p050c1.InterfaceC7331d;
import p050c1.InterfaceC7334g;
import p165d1.C21061g;
import p165d1.C21062h;
import p687w.MediaType;

/* compiled from: TextFieldDragAndDropNode.android.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aÙ\u0002\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u000026\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00042\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2%\b\u0002\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2%\b\u0002\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2%\b\u0002\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2%\b\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2%\b\u0002\u0010\u0019\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lkotlin/Function0;", "", "Lw/a;", "hintMediaTypes", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/y0;", "Lkotlin/ParameterName;", "name", "clipEntry", "Landroidx/compose/ui/platform/z0;", "clipMetadata", "", "onDrop", "Lkotlin/Function1;", "Lc1/b;", "", "dragAndDropRequestPermission", "event", "onStarted", "onEntered", "Ld1/g;", "position", "onMoved", "onChanged", "onExited", "onEnded", "Lc1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lc1/d;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.g3 */
/* loaded from: classes.dex */
public final class C2446g3 {

    /* compiled from: TextFieldDragAndDropNode.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lc1/b;", "dragAndDropEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc1/b;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.input.internal.g3$a */
    public static final class a extends Lambda implements Function1<C7329b, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Set<MediaType>> f12706d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function0<? extends Set<MediaType>> function0) {
            super(1);
            this.f12706d = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull C7329b c7329b) {
            ClipDescription clipDescription = C7336i.m30907b(c7329b).getClipDescription();
            Set<MediaType> setInvoke = this.f12706d.invoke();
            boolean z14 = false;
            if (!(setInvoke instanceof Collection) || !setInvoke.isEmpty()) {
                for (MediaType mediaType : setInvoke) {
                    if (Intrinsics.m123810e(mediaType, MediaType.INSTANCE.m246969a()) || clipDescription.hasMimeType(mediaType.getRepresentation())) {
                        z14 = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z14);
        }
    }

    /* compiled from: TextFieldDragAndDropNode.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\t¨\u0006\u000e"}, m122960d2 = {"androidx/compose/foundation/text/input/internal/g3$b", "Lc1/g;", "Lc1/b;", "event", "", "p1", "(Lc1/b;)Z", "", "s0", "(Lc1/b;)V", "j1", "v1", "A0", "G1", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.g3$b */
    public static final class b implements InterfaceC7334g {

        /* renamed from: d */
        public final /* synthetic */ Function1<C7329b, Unit> f12707d;

        /* renamed from: e */
        public final /* synthetic */ Function2<C3550y0, C3554z0, Boolean> f12708e;

        /* renamed from: f */
        public final /* synthetic */ Function1<C7329b, Unit> f12709f;

        /* renamed from: g */
        public final /* synthetic */ Function1<C7329b, Unit> f12710g;

        /* renamed from: h */
        public final /* synthetic */ Function1<C21061g, Unit> f12711h;

        /* renamed from: i */
        public final /* synthetic */ Function1<C7329b, Unit> f12712i;

        /* renamed from: j */
        public final /* synthetic */ Function1<C7329b, Unit> f12713j;

        /* renamed from: k */
        public final /* synthetic */ Function1<C7329b, Unit> f12714k;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super C7329b, Unit> function1, Function2<? super C3550y0, ? super C3554z0, Boolean> function2, Function1<? super C7329b, Unit> function12, Function1<? super C7329b, Unit> function13, Function1<? super C21061g, Unit> function14, Function1<? super C7329b, Unit> function15, Function1<? super C7329b, Unit> function16, Function1<? super C7329b, Unit> function17) {
            this.f12707d = function1;
            this.f12708e = function2;
            this.f12709f = function12;
            this.f12710g = function13;
            this.f12711h = function14;
            this.f12712i = function15;
            this.f12713j = function16;
            this.f12714k = function17;
        }

        @Override // p050c1.InterfaceC7334g
        /* renamed from: A0 */
        public void mo9393A0(@NotNull C7329b event) {
            Function1<C7329b, Unit> function1 = this.f12712i;
            if (function1 != null) {
                function1.invoke(event);
                Unit unit = Unit.f159932a;
            }
        }

        @Override // p050c1.InterfaceC7334g
        /* renamed from: G1 */
        public void mo9394G1(@NotNull C7329b event) {
            Function1<C7329b, Unit> function1 = this.f12714k;
            if (function1 != null) {
                function1.invoke(event);
                Unit unit = Unit.f159932a;
            }
        }

        @Override // p050c1.InterfaceC7334g
        /* renamed from: j1 */
        public void mo9395j1(@NotNull C7329b event) {
            Function1<C7329b, Unit> function1 = this.f12710g;
            if (function1 != null) {
                function1.invoke(event);
                Unit unit = Unit.f159932a;
            }
        }

        @Override // p050c1.InterfaceC7334g
        /* renamed from: p1 */
        public boolean mo9396p1(@NotNull C7329b event) {
            this.f12707d.invoke(event);
            return this.f12708e.invoke(C3486k.m15100c(C7336i.m30907b(event).getClipData()), C3486k.m15101d(C7336i.m30907b(event).getClipDescription())).booleanValue();
        }

        @Override // p050c1.InterfaceC7334g
        /* renamed from: s0 */
        public void mo9397s0(@NotNull C7329b event) {
            Function1<C7329b, Unit> function1 = this.f12709f;
            if (function1 != null) {
                function1.invoke(event);
                Unit unit = Unit.f159932a;
            }
        }

        @Override // p050c1.InterfaceC7334g
        /* renamed from: v1 */
        public void mo9398v1(@NotNull C7329b event) {
            DragEvent dragEventM30907b = C7336i.m30907b(event);
            Function1<C21061g, Unit> function1 = this.f12711h;
            if (function1 != null) {
                function1.invoke(C21061g.m61887d(C21062h.m61909a(dragEventM30907b.getX(), dragEventM30907b.getY())));
                Unit unit = Unit.f159932a;
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC7331d m9390a(@NotNull Function0<? extends Set<MediaType>> function0, @NotNull Function2<? super C3550y0, ? super C3554z0, Boolean> function2, @NotNull Function1<? super C7329b, Unit> function1, Function1<? super C7329b, Unit> function12, Function1<? super C7329b, Unit> function13, Function1<? super C21061g, Unit> function14, Function1<? super C7329b, Unit> function15, Function1<? super C7329b, Unit> function16, Function1<? super C7329b, Unit> function17) {
        return C7333f.m30894b(new a(function0), new b(function1, function2, function12, function13, function14, function16, function15, function17));
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC7331d m9391b(Function0 function0, Function2 function2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, Function1 function17, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            function12 = null;
        }
        if ((i14 & 16) != 0) {
            function13 = null;
        }
        if ((i14 & 32) != 0) {
            function14 = null;
        }
        if ((i14 & 64) != 0) {
            function15 = null;
        }
        if ((i14 & 128) != 0) {
            function16 = null;
        }
        if ((i14 & 256) != 0) {
            function17 = null;
        }
        return m9390a(function0, function2, function1, function12, function13, function14, function15, function16, function17);
    }
}
