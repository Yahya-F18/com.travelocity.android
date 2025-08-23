package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import p002a0.C0007c;
import p002a0.C0008d;
import p002a0.C0010f;
import p002a0.C0011g;
import p002a0.InterfaceC0013i;
import p002a0.InterfaceC0014j;
import p002a0.InterfaceC0018n;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import p501p1.C59292p;
import p501p1.InterfaceC59266g;
import p501p1.InterfaceC59290o;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: Indication.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/foundation/w;", "Landroidx/compose/foundation/p0;", "<init>", "()V", "La0/j;", "interactionSource", "Lp1/g;", "b", "(La0/j;)Lp1/g;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.w */
/* loaded from: classes.dex */
public final class C2658w implements InterfaceC2265p0 {

    /* renamed from: a */
    @NotNull
    public static final C2658w f13754a = new C2658w();

    /* compiled from: Indication.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\u0007*\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/foundation/w$a;", "Landroidx/compose/ui/Modifier$a;", "Lp1/o;", "La0/j;", "interactionSource", "<init>", "(La0/j;)V", "", "onAttach", "()V", "Lf1/c;", "draw", "(Lf1/c;)V", "d", "La0/j;", "", "e", "Z", "isPressed", PhoneLaunchActivity.TAG, "isHovered", "g", "isFocused", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.w$a */
    public static final class a extends Modifier.AbstractC3066a implements InterfaceC59290o {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC0014j interactionSource;

        /* renamed from: e, reason: from kotlin metadata */
        public boolean isPressed;

        /* renamed from: f, reason: from kotlin metadata */
        public boolean isHovered;

        /* renamed from: g, reason: from kotlin metadata */
        public boolean isFocused;

        /* compiled from: Indication.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1", m123675f = "Indication.kt", m123676l = {240}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.w$a$a, reason: collision with other inner class name */
        public static final class C89156a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f13759d;

            /* compiled from: Indication.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"La0/i;", "interaction", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.foundation.w$a$a$a, reason: collision with other inner class name */
            public static final class C89157a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ Ref.IntRef f13761d;

                /* renamed from: e */
                public final /* synthetic */ Ref.IntRef f13762e;

                /* renamed from: f */
                public final /* synthetic */ Ref.IntRef f13763f;

                /* renamed from: g */
                public final /* synthetic */ a f13764g;

                public C89157a(Ref.IntRef intRef, Ref.IntRef intRef2, Ref.IntRef intRef3, a aVar) {
                    this.f13761d = intRef;
                    this.f13762e = intRef2;
                    this.f13763f = intRef3;
                    this.f13764g = aVar;
                }

                @Override // aw3.InterfaceC5606j
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(@NotNull InterfaceC0013i interfaceC0013i, @NotNull Continuation<? super Unit> continuation) {
                    boolean z14 = true;
                    if (interfaceC0013i instanceof InterfaceC0018n.b) {
                        this.f13761d.f160326d++;
                    } else if (interfaceC0013i instanceof InterfaceC0018n.c) {
                        Ref.IntRef intRef = this.f13761d;
                        intRef.f160326d--;
                    } else if (interfaceC0013i instanceof InterfaceC0018n.a) {
                        Ref.IntRef intRef2 = this.f13761d;
                        intRef2.f160326d--;
                    } else if (interfaceC0013i instanceof C0010f) {
                        this.f13762e.f160326d++;
                    } else if (interfaceC0013i instanceof C0011g) {
                        Ref.IntRef intRef3 = this.f13762e;
                        intRef3.f160326d--;
                    } else if (interfaceC0013i instanceof C0007c) {
                        this.f13763f.f160326d++;
                    } else if (interfaceC0013i instanceof C0008d) {
                        Ref.IntRef intRef4 = this.f13763f;
                        intRef4.f160326d--;
                    }
                    boolean z15 = false;
                    boolean z16 = this.f13761d.f160326d > 0;
                    boolean z17 = this.f13762e.f160326d > 0;
                    boolean z18 = this.f13763f.f160326d > 0;
                    if (this.f13764g.isPressed != z16) {
                        this.f13764g.isPressed = z16;
                        z15 = true;
                    }
                    if (this.f13764g.isHovered != z17) {
                        this.f13764g.isHovered = z17;
                        z15 = true;
                    }
                    if (this.f13764g.isFocused != z18) {
                        this.f13764g.isFocused = z18;
                    } else {
                        z14 = z15;
                    }
                    if (z14) {
                        C59292p.m185386a(this.f13764g);
                    }
                    return Unit.f159932a;
                }
            }

            public C89156a(Continuation<? super C89156a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return a.this.new C89156a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f13759d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Ref.IntRef intRef = new Ref.IntRef();
                    Ref.IntRef intRef2 = new Ref.IntRef();
                    Ref.IntRef intRef3 = new Ref.IntRef();
                    InterfaceC5604i<InterfaceC0013i> interfaceC5604iMo15c = a.this.interactionSource.mo15c();
                    C89157a c89157a = new C89157a(intRef, intRef2, intRef3, a.this);
                    this.f13759d = 1;
                    if (interfaceC5604iMo15c.collect(c89157a, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89156a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public a(@NotNull InterfaceC0014j interfaceC0014j) {
            this.interactionSource = interfaceC0014j;
        }

        @Override // p501p1.InterfaceC59290o
        public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
            interfaceC26241c.mo77875z0();
            if (this.isPressed) {
                InterfaceC26244f.m77888i1(interfaceC26241c, Color.m13120n(Color.INSTANCE.m13131a(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), 0L, interfaceC26241c.mo77893d(), 0.0f, null, null, 0, 122, null);
            } else if (this.isHovered || this.isFocused) {
                InterfaceC26244f.m77888i1(interfaceC26241c, Color.m13120n(Color.INSTANCE.m13131a(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), 0L, interfaceC26241c.mo77893d(), 0.0f, null, null, 0, 122, null);
            }
        }

        @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
        public void onAttach() {
            C84086k.m264625d(getCoroutineScope(), null, null, new C89156a(null), 3, null);
        }
    }

    @Override // androidx.compose.foundation.InterfaceC2265p0
    @NotNull
    /* renamed from: b */
    public InterfaceC59266g mo8502b(@NotNull InterfaceC0014j interactionSource) {
        return new a(interactionSource);
    }

    public boolean equals(Object other) {
        return other == this;
    }

    public int hashCode() {
        return -1;
    }
}
