package kotlin;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18461t0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import id3.EnumC34096a;
import ke.UITertiaryButton;
import ke.UiPrimaryButton;
import ke.UiSecondaryButton;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75356c;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCreateCustomLinkRequestInput;
import md0.AffiliatesCreateLinkRequestInput;
import md0.AffiliatesJourneyContextInput;
import md0.AffiliatesPropertyContextInput;
import md0.ContextInput;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p317ic.CreateAffiliateCustomLinkMutation;
import p378kc.AffiliatesCopyLinkAction;
import p378kc.AffiliatesCustomLinkForm;
import p378kc.AffiliatesSwitch;
import p378kc.AffiliatesTransitionButton;
import p396l2.C42759h;
import p689w1.EnumC78664a;
import qr1.C62963h;
import re.EgdsTextInputField;
import rz2.C66903q;
import sb3.AbstractC68185j;
import sb3.EnumC68193r;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: DescriptiveLinkFormComponent.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u001a3\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a)\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u0012\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a9\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a3\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u0002H\u0007¢\u0006\u0004\b!\u0010\"\u001a;\u0010&\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010$\u001a\u00020\u00032\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0007¢\u0006\u0004\b&\u0010'\u001aC\u0010+\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010(\u001a\u00020\t2\u0006\u0010*\u001a\u00020)2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0001¢\u0006\u0004\b+\u0010,\u001a%\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b/\u00100\u001a'\u00103\u001a\u00020\u00062\u0006\u00101\u001a\u00020\t2\u0006\u0010*\u001a\u00020)2\u0006\u00102\u001a\u00020\u0003H\u0001¢\u0006\u0004\b3\u00104¨\u00067²\u0006\u0010\u00105\u001a\u0004\u0018\u00010\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00106\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00102\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\f\u0010$\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, m122960d2 = {"Lkc/mt;", "affiliatesTransitionButton", "Ln0/i1;", "", "showToast", "isCopied", "", "C", "(Lkc/mt;Ln0/i1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "", "urlLabel", "url", "urlDescription", "x", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function0;", "onDismiss", "onViewStats", "t", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lkc/wr$c;", "switch", "Lkotlin/Function1;", "onSwitchChange", "switchState", "H", "(Lkc/wr$c;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "K", "(Landroidx/compose/runtime/a;I)V", "Lkc/v9;", "customLinkForm", "currentErrorMsg", "userTextState", "Z", "(Lkc/v9;Ln0/i1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "onCustomLinkCancel", "isSaveButtonEnabled", "onSaveButtonClick", "O", "(Lkc/v9;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "errorMessage", "Ljj1/b4;", "affiliateViewModel", "Q", "(Lkc/v9;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljj1/b4;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lkc/s7;", "affiliatesCopyLinkAction", "M", "(Lkc/s7;Ln0/i1;Landroidx/compose/runtime/a;I)V", "userText", "isIncludeDates", "z", "(Ljava/lang/String;Ljj1/b4;ZLandroidx/compose/runtime/a;I)V", "copyButtonLabel", "isSaveCustomLinkClicked", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jj1.ca */
/* loaded from: classes18.dex */
public final class C36741ca {

    /* compiled from: DescriptiveLinkFormComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.DescriptiveLinkFormComponentKt$CallAffiliateCreateVanityLinkMutation$2$1", m123675f = "DescriptiveLinkFormComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: jj1.ca$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141181d;

        /* renamed from: e */
        public final /* synthetic */ C36723b4 f141182e;

        /* renamed from: f */
        public final /* synthetic */ CreateAffiliateCustomLinkMutation f141183f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C36723b4 c36723b4, CreateAffiliateCustomLinkMutation createAffiliateCustomLinkMutation, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f141182e = c36723b4;
            this.f141183f = createAffiliateCustomLinkMutation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f141182e, this.f141183f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f141181d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f141182e.m109801s3(this.f141183f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DescriptiveLinkFormComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.DescriptiveLinkFormComponentKt$CopyButtonComponent$1$1", m123675f = "DescriptiveLinkFormComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: jj1.ca$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141184d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f141185e;

        /* renamed from: f */
        public final /* synthetic */ String f141186f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f141187g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<String> f141188h;

        /* renamed from: i */
        public final /* synthetic */ long f141189i;

        /* renamed from: j */
        public final /* synthetic */ String f141190j;

        /* compiled from: DescriptiveLinkFormComponent.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.DescriptiveLinkFormComponentKt$CopyButtonComponent$1$1$1", m123675f = "DescriptiveLinkFormComponent.kt", m123676l = {94}, m123677m = "invokeSuspend")
        /* renamed from: jj1.ca$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f141191d;

            /* renamed from: e */
            public final /* synthetic */ long f141192e;

            /* renamed from: f */
            public final /* synthetic */ String f141193f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<String> f141194g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j14, String str, InterfaceC53449i1<String> interfaceC53449i1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f141192e = j14;
                this.f141193f = str;
                this.f141194g = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f141192e, this.f141193f, this.f141194g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f141191d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    long j14 = this.f141192e;
                    this.f141191d = 1;
                    if (C84143y0.m264760b(j14, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                C36741ca.m110021E(this.f141194g, this.f141193f);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<Boolean> interfaceC53449i1, String str, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<String> interfaceC53449i12, long j14, String str2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f141185e = interfaceC53449i1;
            this.f141186f = str;
            this.f141187g = interfaceC84103o0;
            this.f141188h = interfaceC53449i12;
            this.f141189i = j14;
            this.f141190j = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f141185e, this.f141186f, this.f141187g, this.f141188h, this.f141189i, this.f141190j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f141184d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f141185e.getValue().booleanValue()) {
                C36741ca.m110021E(this.f141188h, this.f141186f);
                C84086k.m264625d(this.f141187g, null, null, new a(this.f141189i, this.f141190j, this.f141188h, null), 3, null);
                this.f141185e.setValue(Boxing.m123669a(false));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DescriptiveLinkFormComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.DescriptiveLinkFormComponentKt$CopyButtonComponent$2$1$1", m123675f = "DescriptiveLinkFormComponent.kt", m123676l = {114}, m123677m = "invokeSuspend")
    /* renamed from: jj1.ca$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141195d;

        /* renamed from: e */
        public final /* synthetic */ long f141196e;

        /* renamed from: f */
        public final /* synthetic */ String f141197f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<String> f141198g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j14, String str, InterfaceC53449i1<String> interfaceC53449i1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f141196e = j14;
            this.f141197f = str;
            this.f141198g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f141196e, this.f141197f, this.f141198g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f141195d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                long j14 = this.f141196e;
                this.f141195d = 1;
                if (C84143y0.m264760b(j14, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C36741ca.m110021E(this.f141198g, this.f141197f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DescriptiveLinkFormComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.DescriptiveLinkFormComponentKt$ToastMessageNCopyToClipBoard$1$1$1", m123675f = "DescriptiveLinkFormComponent.kt", m123676l = {429}, m123677m = "invokeSuspend")
    /* renamed from: jj1.ca$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141199d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f141200e;

        /* renamed from: f */
        public final /* synthetic */ String f141201f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f141202g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C2749h3 c2749h3, String str, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f141200e = c2749h3;
            this.f141201f = str;
            this.f141202g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f141200e, this.f141201f, this.f141202g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            d dVar;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f141199d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.f141200e;
                String str = this.f141201f;
                this.f141199d = 1;
                dVar = this;
                if (C2749h3.m10859e(c2749h3, str, null, null, dVar, 6, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                dVar = this;
            }
            dVar.f141202g.setValue(Boxing.m123669a(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DescriptiveLinkFormComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.DescriptiveLinkFormComponentKt$VanityLinkComponent$1$1", m123675f = "DescriptiveLinkFormComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: jj1.ca$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141203d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<String> f141204e;

        /* renamed from: f */
        public final /* synthetic */ String f141205f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC53449i1<String> interfaceC53449i1, String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f141204e = interfaceC53449i1;
            this.f141205f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f141204e, this.f141205f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f141203d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f141204e.setValue(this.f141205f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DescriptiveLinkFormComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.DescriptiveLinkFormComponentKt$VanityLinkInputComponent$4$1", m123675f = "DescriptiveLinkFormComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: jj1.ca$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f141206d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f141207e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C3143y c3143y, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f141207e = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f141207e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f141206d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f141207e.m13095g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m110017A(String str, C36723b4 c36723b4, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110072z(str, c36723b4, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m110018B(String str, C36723b4 c36723b4, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110072z(str, c36723b4, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* renamed from: C */
    public static final void m110019C(@NotNull final AffiliatesTransitionButton affiliatesTransitionButton, @NotNull final InterfaceC53449i1<Boolean> showToast, @NotNull InterfaceC53449i1<Boolean> isCopied, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC74590v interfaceC74590v;
        ?? r34;
        boolean z14;
        final InterfaceC53449i1<Boolean> interfaceC53449i1;
        InterfaceC53449i1 interfaceC53449i12;
        String str;
        final long j14;
        InterfaceC3048a interfaceC3048a2;
        final InterfaceC53449i1<Boolean> interfaceC53449i13;
        final AffiliatesTransitionButton affiliatesTransitionButton2;
        UiPrimaryButton.Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(affiliatesTransitionButton, "affiliatesTransitionButton");
        Intrinsics.checkNotNullParameter(showToast, "showToast");
        Intrinsics.checkNotNullParameter(isCopied, "isCopied");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1375650235);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesTransitionButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showToast) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(isCopied) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC53449i13 = showToast;
            affiliatesTransitionButton2 = affiliatesTransitionButton;
            interfaceC53449i1 = isCopied;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1375650235, i15, -1, "com.eg.shareduicomponents.affiliate.CopyButtonComponent (DescriptiveLinkFormComponent.kt:72)");
            }
            interfaceC3048aMo12172C.mo12271u(-1187596683);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18467w0.m46480b(null, (C2749h3) objMo12199O, EnumC68193r.f272842d, interfaceC3048aMo12172C, 432, 1);
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            long transitionInSecs = affiliatesTransitionButton.getTransitionInSecs() * 1000;
            UiPrimaryButton uiPrimaryButton = affiliatesTransitionButton.getDefaultButton().getAffiliatesButton().getButton().getUiPrimaryButton();
            String primary = uiPrimaryButton != null ? uiPrimaryButton.getPrimary() : null;
            UiPrimaryButton uiPrimaryButton2 = affiliatesTransitionButton.getTransitionButton().getAffiliatesButton().getButton().getUiPrimaryButton();
            String primary2 = uiPrimaryButton2 != null ? uiPrimaryButton2.getPrimary() : null;
            UiPrimaryButton uiPrimaryButton3 = affiliatesTransitionButton.getTransitionButton().getAffiliatesButton().getButton().getUiPrimaryButton();
            String token = (uiPrimaryButton3 == null || (icon = uiPrimaryButton3.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
            interfaceC3048aMo12172C.mo12271u(-1187572786);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__copy_content;
            interfaceC3048aMo12172C.mo12271u(-1187569820);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(primary, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1187567254);
            int i16 = i15;
            boolean zMo12268t = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12268t(primary2) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12286z(transitionInSecs) | interfaceC3048aMo12172C.mo12268t(primary);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O4 == companion.m12453a()) {
                String str2 = primary2;
                interfaceC74590v = interfaceC74590vM234673a;
                r34 = 0;
                z14 = false;
                b bVar = new b(isCopied, str2, coroutineScope, interfaceC53449i14, transitionInSecs, primary, null);
                interfaceC53449i1 = isCopied;
                interfaceC53449i12 = interfaceC53449i14;
                str = str2;
                j14 = transitionInSecs;
                interfaceC3048aMo12172C.mo12187I(bVar);
                objMo12199O4 = bVar;
            } else {
                interfaceC74590v = interfaceC74590vM234673a;
                r34 = 0;
                z14 = false;
                str = primary2;
                interfaceC53449i1 = isCopied;
                interfaceC53449i12 = interfaceC53449i14;
                j14 = transitionInSecs;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O4, interfaceC3048aMo12172C, 6);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), new AbstractC82436f.Leading(iIntValue, r34, 2, r34), m110020D(interfaceC53449i12), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, r34), "copyLinkButton");
            interfaceC3048aMo12172C.mo12271u(-1187544266);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(str) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12286z(j14) | interfaceC3048aMo12172C.mo12268t(primary) | ((i16 & 112) != 32 ? z14 : true) | interfaceC3048aMo12172C.mo12203Q(affiliatesTransitionButton) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O5 == companion.m12453a()) {
                final String str3 = str;
                final InterfaceC74590v interfaceC74590v2 = interfaceC74590v;
                final InterfaceC53449i1 interfaceC53449i15 = interfaceC53449i12;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                final String str4 = primary;
                Function0 function0 = new Function0() { // from class: jj1.p9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36741ca.m110022F(str3, coroutineScope, showToast, affiliatesTransitionButton, interfaceC53449i15, j14, str4, interfaceC74590v2);
                    }
                };
                interfaceC53449i13 = showToast;
                affiliatesTransitionButton2 = affiliatesTransitionButton;
                interfaceC3048a2.mo12187I(function0);
                objMo12199O5 = function0;
            } else {
                interfaceC53449i13 = showToast;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                affiliatesTransitionButton2 = affiliatesTransitionButton;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048aMo12172C = interfaceC3048a2;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O5, modifierM15206a, null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.q9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36741ca.m110023G(affiliatesTransitionButton2, interfaceC53449i13, interfaceC53449i1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final String m110020D(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: E */
    public static final void m110021E(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: F */
    public static final Unit m110022F(String str, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, AffiliatesTransitionButton affiliatesTransitionButton, InterfaceC53449i1 interfaceC53449i12, long j14, String str2, InterfaceC74590v interfaceC74590v) {
        m110021E(interfaceC53449i12, str);
        C84086k.m264625d(interfaceC84103o0, null, null, new c(j14, str2, interfaceC53449i12, null), 3, null);
        interfaceC53449i1.setValue(Boolean.TRUE);
        AffiliatesCopyLinkAction affiliatesCopyLinkAction = affiliatesTransitionButton.getTransitionButton().getAffiliatesButton().getAction().getAffiliatesButtonAction().getAffiliatesCopyLinkAction();
        if (affiliatesCopyLinkAction != null) {
            C75879b.m237810i1(interfaceC74590v, affiliatesCopyLinkAction, "Create Link Panel");
        }
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m110023G(AffiliatesTransitionButton affiliatesTransitionButton, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110019C(affiliatesTransitionButton, interfaceC53449i1, interfaceC53449i12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m110024H(@NotNull final AffiliatesSwitch.Switch r202, @NotNull final Function1<? super Boolean, Unit> onSwitchChange, @NotNull final InterfaceC53449i1<Boolean> switchState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(r202, "switch");
        Intrinsics.checkNotNullParameter(onSwitchChange, "onSwitchChange");
        Intrinsics.checkNotNullParameter(switchState, "switchState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1210044864);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(r202) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSwitchChange) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(switchState) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1210044864, i15, -1, "com.eg.shareduicomponents.affiliate.CustomizeLinkSwitchComponent (DescriptiveLinkFormComponent.kt:201)");
            }
            String checkedLabel = r202.getEgdsStandardSwitch().getCheckedLabel();
            boolean zBooleanValue = switchState.getValue().booleanValue();
            EnumC34096a enumC34096a = EnumC34096a.f129472r;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 3, null), "customLinkSwitch");
            interfaceC3048aMo12172C.mo12271u(1883700937);
            boolean z14 = ((i15 & 896) == 256) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: jj1.r9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36741ca.m110025I(switchState, onSwitchChange, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18461t0.m46410a(checkedLabel, (Function1) objMo12199O, modifierM15206a, zBooleanValue, null, true, enumC34096a, interfaceC3048aMo12172C, 1769472, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.s9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36741ca.m110026J(r202, onSwitchChange, switchState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m110025I(InterfaceC53449i1 interfaceC53449i1, Function1 function1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m110026J(AffiliatesSwitch.Switch r04, Function1 function1, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110024H(r04, function1, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m110027K(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-622506698);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-622506698, i14, -1, "com.eg.shareduicomponents.affiliate.LoaderOverlaySpinner (DescriptiveLinkFormComponent.kt:220)");
            }
            InterfaceC3070c interfaceC3070cM12810m = InterfaceC3070c.INSTANCE.m12810m();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7571f(companion, 0.0f, 1, null), Color.m13120n(C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM6778d, 0.0f, C42759h.m134762p(c18518c.m48509y5(interfaceC3048aMo12172C, i15) + c18518c.m48144E5(interfaceC3048aMo12172C, i15)), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12810m, false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18422e0.m45866b(AbstractC68185j.c.f272777i, C3519q2.m15206a(companion, "spinnerTestTag"), null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j | 48, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.v9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36741ca.m110028L(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m110028L(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110027K(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m110029M(@NotNull final AffiliatesCopyLinkAction affiliatesCopyLinkAction, @NotNull final InterfaceC53449i1<Boolean> showToast, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(affiliatesCopyLinkAction, "affiliatesCopyLinkAction");
        Intrinsics.checkNotNullParameter(showToast, "showToast");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(357732322);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesCopyLinkAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showToast) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(357732322, i16, -1, "com.eg.shareduicomponents.affiliate.ToastMessageNCopyToClipBoard (DescriptiveLinkFormComponent.kt:413)");
            }
            interfaceC3048aMo12172C.mo12271u(848398105);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C2749h3 c2749h3 = (C2749h3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            C18467w0.m46480b(C3519q2.m15206a(Modifier.INSTANCE, "toast"), c2749h3, EnumC68193r.f272842d, interfaceC3048aMo12172C, 438, 0);
            String text = affiliatesCopyLinkAction.getToast().getText();
            String url = affiliatesCopyLinkAction.getUrl();
            Object systemService = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getSystemService("clipboard");
            Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("", url));
            interfaceC3048aMo12172C.mo12271u(1978127264);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(text) | ((i16 & 112) == 32);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new d(c2749h3, text, showToast, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C84086k.m264625d(coroutineScope, null, null, (Function2) objMo12199O3, 3, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.w9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36741ca.m110030N(affiliatesCopyLinkAction, showToast, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m110030N(AffiliatesCopyLinkAction affiliatesCopyLinkAction, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110029M(affiliatesCopyLinkAction, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m110031O(@NotNull final AffiliatesCustomLinkForm customLinkForm, @NotNull final Function0<Unit> onCustomLinkCancel, final boolean z14, @NotNull final Function0<Unit> onSaveButtonClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(customLinkForm, "customLinkForm");
        Intrinsics.checkNotNullParameter(onCustomLinkCancel, "onCustomLinkCancel");
        Intrinsics.checkNotNullParameter(onSaveButtonClick, "onSaveButtonClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1147821476);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(customLinkForm) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCustomLinkCancel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSaveButtonClick) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1147821476, i15, -1, "com.eg.shareduicomponents.affiliate.VanityLinkActionButtonsComponent (DescriptiveLinkFormComponent.kt:288)");
            }
            UiSecondaryButton uiSecondaryButton = customLinkForm.getSaveButton().getAffiliatesButton().getButton().getUiSecondaryButton();
            UITertiaryButton uITertiaryButton = customLinkForm.getCancelButton().getAffiliatesButton().getButton().getUITertiaryButton();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            EnumC82438h enumC82438h = EnumC82438h.f340253g;
            AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(enumC82438h);
            String primary = uiSecondaryButton != null ? uiSecondaryButton.getPrimary() : null;
            String primary2 = null;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(secondary, null, primary, false, z14, false, null, 106, null);
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(enumC82438h, null, 2, null);
            if (uITertiaryButton != null) {
                primary2 = uITertiaryButton.getPrimary();
            }
            EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(tertiary, null, primary2, false, false, false, null, 122, null);
            EGDSButtonKt.m45617f(eGDSButtonAttributes, onSaveButtonClick, C3519q2.m15206a(companion, "saveCustomLinkButton"), null, interfaceC3048aMo12172C, ((i15 >> 6) & 112) | 384, 8);
            EGDSButtonKt.m45617f(eGDSButtonAttributes2, onCustomLinkCancel, C3519q2.m15206a(C1998d1.m7352o(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), "cancelCustomLinkButton"), null, interfaceC3048aMo12172C, i15 & 112, 8);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.ba
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36741ca.m110032P(customLinkForm, onCustomLinkCancel, z14, onSaveButtonClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m110032P(AffiliatesCustomLinkForm affiliatesCustomLinkForm, Function0 function0, boolean z14, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110031O(affiliatesCustomLinkForm, function0, z14, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0165  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m110033Q(@org.jetbrains.annotations.NotNull final p378kc.AffiliatesCustomLinkForm r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r39, @org.jetbrains.annotations.NotNull final java.lang.String r40, @org.jetbrains.annotations.NotNull final kotlin.C36723b4 r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44) {
        /*
            Method dump skipped, instructions count: 889
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C36741ca.m110033Q(kc.v9, kotlin.jvm.functions.Function0, java.lang.String, jj1.b4, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: R */
    public static final boolean m110034R(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: S */
    public static final void m110035S(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: T */
    public static final boolean m110036T(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: U */
    public static final void m110037U(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: V */
    public static final boolean m110038V(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: W */
    public static final Unit m110039W(InterfaceC53449i1 interfaceC53449i1, EnumC78664a toggleableState) {
        Intrinsics.checkNotNullParameter(toggleableState, "toggleableState");
        m110037U(interfaceC53449i1, toggleableState == EnumC78664a.On);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m110040X(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14) {
        if (((CharSequence) interfaceC53449i1.getValue()).length() != 0 || m110036T(interfaceC53449i13)) {
            m110035S(interfaceC53449i14, true);
        } else {
            interfaceC53449i12.setValue("Your affiliate tag must be 3-40 characters in length and include only lowercase letters, numbers, hyphens, or underscores.");
        }
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m110041Y(AffiliatesCustomLinkForm affiliatesCustomLinkForm, Function0 function0, String str, C36723b4 c36723b4, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110033Q(affiliatesCustomLinkForm, function0, str, c36723b4, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final void m110042Z(@NotNull final AffiliatesCustomLinkForm customLinkForm, @NotNull final InterfaceC53449i1<String> currentErrorMsg, @NotNull final InterfaceC53449i1<String> userTextState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        Intrinsics.checkNotNullParameter(customLinkForm, "customLinkForm");
        Intrinsics.checkNotNullParameter(currentErrorMsg, "currentErrorMsg");
        Intrinsics.checkNotNullParameter(userTextState, "userTextState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-445707601);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(customLinkForm) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(currentErrorMsg) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(userTextState) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-445707601, i15, -1, "com.eg.shareduicomponents.affiliate.VanityLinkInputComponent (DescriptiveLinkFormComponent.kt:240)");
            }
            interfaceC3048aMo12172C.mo12271u(1937719650);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1937722059);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53493s2.m167617d(new Function0() { // from class: jj1.k9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36741ca.m110044a0(userTextState);
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            EgdsTextInputField egdsTextInputField = customLinkForm.getPageHandle().getAffiliatesTextInputField().getHandle().getEgdsTextInputField();
            String heading = customLinkForm.getPageHandle().getAffiliatesTextInputField().getHeading();
            interfaceC3048aMo12172C.mo12271u(1937734535);
            if (heading == null) {
                i16 = i15;
            } else {
                i16 = i15;
                C18465v0.m46468a(heading, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String label = egdsTextInputField.getLabel();
            String value = currentErrorMsg.getValue();
            if (value.length() == 0) {
                value = (String) interfaceC53426d3.getValue();
            }
            String str = value;
            Modifier modifierM13102a = C3144z.m13102a(C3519q2.m15206a(Modifier.INSTANCE, "customVanityLinkUserInputTag"), c3143y);
            interfaceC3048aMo12172C.mo12271u(1937746192);
            boolean z14 = ((i16 & 112) == 32) | ((i16 & 896) == 256);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: jj1.l9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C36741ca.m110046b0(currentErrorMsg, userTextState, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C75356c.m236279c(label, modifierM13102a, null, null, null, str, null, null, null, true, false, false, 0, null, null, null, (Function1) objMo12199O3, interfaceC3048aMo12172C, 805306368, 0, 64988);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            Unit unit2 = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1937754694);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new f(c3143y, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit2, (Function2) objMo12199O4, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.m9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36741ca.m110048c0(customLinkForm, currentErrorMsg, userTextState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: a0 */
    public static final String m110044a0(InterfaceC53449i1 interfaceC53449i1) {
        return C36734c3.f141119a.m109922h((String) interfaceC53449i1.getValue()) ? "" : "Your affiliate tag must be 3-40 characters in length and include only lowercase letters, numbers, hyphens, or underscores.";
    }

    /* renamed from: b0 */
    public static final Unit m110046b0(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue("");
        interfaceC53449i12.setValue(it);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m110048c0(AffiliatesCustomLinkForm affiliatesCustomLinkForm, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110042Z(affiliatesCustomLinkForm, interfaceC53449i1, interfaceC53449i12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m110066t(@NotNull final Function0<Unit> onDismiss, @NotNull final Function0<Unit> onViewStats, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onViewStats, "onViewStats");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(274737530);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onViewStats) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(274737530, i16, -1, "com.eg.shareduicomponents.affiliate.AffiliateCreateLinkToolBar (DescriptiveLinkFormComponent.kt:161)");
            }
            AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7574i = C2043r1.m7574i(companion, C18518c.f60317a.m48185J6(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AbstractC82436f.IconOnly iconOnly = new AbstractC82436f.IconOnly(C18515R.drawable.icon__close, "");
            EnumC82438h enumC82438h = EnumC82438h.f340257k;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(enumC82438h, null, 2, null), iconOnly, null, false, false, false, null, 124, null);
            interfaceC3048aMo12172C.mo12271u(-1369407385);
            boolean z14 = (i16 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: jj1.j9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C36741ca.m110067u(onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, null, null, interfaceC3048aMo12172C, 0, 12);
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1369404261);
            if (C36721b2.m109736b(abstractC74583o)) {
                EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(enumC82438h, null, 2, null), new AbstractC82436f.IconOnly(C18515R.drawable.icon__data_trends, ""), null, false, false, false, null, 124, null);
                interfaceC3048aMo12172C.mo12271u(-1369389591);
                boolean z15 = (i16 & 112) == 32;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: jj1.t9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C36741ca.m110068v(onViewStats);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes2, (Function0) objMo12199O2, null, null, interfaceC3048aMo12172C, 0, 12);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.u9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36741ca.m110069w(onDismiss, onViewStats, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m110067u(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m110068v(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m110069w(Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110066t(function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m110070x(@NotNull String urlLabel, @NotNull final String url, String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        final String str3;
        Intrinsics.checkNotNullParameter(urlLabel, "urlLabel");
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-862970780);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(urlLabel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(url) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = urlLabel;
            str3 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-862970780, i16, -1, "com.eg.shareduicomponents.affiliate.AffiliateUrlComponent (DescriptiveLinkFormComponent.kt:126)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            EnumC52076d enumC52076d = EnumC52076d.f208148e;
            C33519j.Companion companion3 = C33519j.INSTANCE;
            AbstractC52073a.b bVar = new AbstractC52073a.b(enumC52076d, null, companion3.m99525a(), null, 10, null);
            Modifier modifierM15206a = C3519q2.m15206a(companion, "affiliateLabel");
            int i17 = AbstractC52073a.b.f208126f;
            C18465v0.m46468a(urlLabel, bVar, modifierM15206a, 0, 0, null, interfaceC3048aMo12172C, (i16 & 14) | 384 | (i17 << 3), 56);
            C18465v0.m46468a(url, new AbstractC52073a.d(enumC52076d, null, companion3.m99530f(), null, 10, null), C3519q2.m15206a(companion, "affiliateURL"), 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 384 | (AbstractC52073a.d.f208128f << 3), 56);
            interfaceC3048aMo12172C.mo12271u(1377520380);
            if (str == null) {
                str2 = urlLabel;
                str3 = str;
            } else {
                str2 = urlLabel;
                str3 = str;
                C18465v0.m46468a(str3, new AbstractC52073a.b(enumC52076d, null, companion3.m99530f(), null, 10, null), C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48183J4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.aa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36741ca.m110071y(str2, url, str3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m110071y(String str, String str2, String str3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m110070x(str, str2, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m110072z(@NotNull final String userText, @NotNull final C36723b4 affiliateViewModel, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC46506w0<AffiliatesPropertyContextInput> abstractC46506w0M161057b;
        AbstractC46506w0<AffiliatesJourneyContextInput> abstractC46506w0M161056a;
        AffiliatesCreateLinkRequestInput request;
        Intrinsics.checkNotNullParameter(userText, "userText");
        Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1007345385);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(userText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliateViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1007345385, i15, -1, "com.eg.shareduicomponents.affiliate.CallAffiliateCreateVanityLinkMutation (DescriptiveLinkFormComponent.kt:439)");
            }
            AffiliatesCreateLinkRequestInput request2 = affiliateViewModel.getCreateLinkQueryParametersModel().getRequest();
            if (request2 == null || (abstractC46506w0M161057b = request2.m161057b()) == null) {
                abstractC46506w0M161057b = AbstractC46506w0.a.f186573b;
            }
            if (!z14 || (request = affiliateViewModel.getCreateLinkQueryParametersModel().getRequest()) == null || (abstractC46506w0M161056a = request.m161056a()) == null) {
                abstractC46506w0M161056a = AbstractC46506w0.a.f186573b;
            }
            AffiliatesCreateCustomLinkRequestInput affiliatesCreateCustomLinkRequestInputM110326a = new C36835k8(new AffiliatesCreateVanityLinkRequestInputConfig("", userText, abstractC46506w0M161057b, abstractC46506w0M161056a)).m110326a();
            C36771f4.f141304a.m110181l(affiliatesCreateCustomLinkRequestInputM110326a);
            ContextInput context = affiliateViewModel.getCreateLinkQueryParametersModel().getContext();
            AffiliatesClientContextInput clientContext = affiliateViewModel.getCreateLinkQueryParametersModel().getClientContext();
            if (context == null || clientContext == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.n9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C36741ca.m110017A(userText, affiliateViewModel, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            CreateAffiliateCustomLinkMutation createAffiliateCustomLinkMutation = new CreateAffiliateCustomLinkMutation(context, clientContext, affiliatesCreateCustomLinkRequestInputM110326a);
            interfaceC3048aMo12172C.mo12271u(1415579690);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliateViewModel) | interfaceC3048aMo12172C.mo12203Q(createAffiliateCustomLinkMutation);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(affiliateViewModel, createAffiliateCustomLinkMutation, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(createAffiliateCustomLinkMutation, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: jj1.o9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C36741ca.m110018B(userText, affiliateViewModel, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
