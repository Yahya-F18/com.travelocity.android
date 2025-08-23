package ak0;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.account.presenter.Presenter;
import com.p063eg.android.core.template.models.TemplateComponent;
import com.p063eg.android.core.template.models.TemplateComponentMetadata;
import com.p063eg.android.core.template.models.TemplateResponse;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: TemplateSection.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\n\u001aK\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042 \u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00060\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0011\u001a\u0004\u0018\u00010\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017²\u0006\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/eg/android/core/template/models/TemplateResponse;", "templateResponse", "", "sectionId", "Lxv3/k0;", "dispatcher", "Lkotlin/Function1;", "Lcom/eg/android/core/template/models/TemplateComponent;", "", "getView", "b", "(Lcom/eg/android/core/template/models/TemplateResponse;Ljava/lang/String;Lxv3/k0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "sectionComponent", "", "k", "(Lcom/eg/android/core/template/models/TemplateComponent;)Ljava/util/List;", "templateComponents", "i", "(Ljava/util/List;Ljava/lang/String;)Lcom/eg/android/core/template/models/TemplateComponent;", "templateComponent", "j", "(Lcom/eg/android/core/template/models/TemplateComponent;Ljava/lang/String;)Lcom/eg/android/core/template/models/TemplateComponent;", "componentList", "template_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ak0.b */
/* loaded from: classes17.dex */
public final class C1244b {

    /* compiled from: TemplateSection.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.template.view.TemplateSectionKt$TemplateSection$1$1", m123675f = "TemplateSection.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME}, m123677m = "invokeSuspend")
    /* renamed from: ak0.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f6358d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC84087k0 f6359e;

        /* renamed from: f */
        public final /* synthetic */ TemplateResponse f6360f;

        /* renamed from: g */
        public final /* synthetic */ String f6361g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<List<TemplateComponent>> f6362h;

        /* compiled from: TemplateSection.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.android.core.template.view.TemplateSectionKt$TemplateSection$1$1$1", m123675f = "TemplateSection.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: ak0.b$a$a, reason: collision with other inner class name */
        public static final class C89055a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f6363d;

            /* renamed from: e */
            public final /* synthetic */ TemplateResponse f6364e;

            /* renamed from: f */
            public final /* synthetic */ String f6365f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<List<TemplateComponent>> f6366g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89055a(TemplateResponse templateResponse, String str, InterfaceC53449i1<List<TemplateComponent>> interfaceC53449i1, Continuation<? super C89055a> continuation) {
                super(2, continuation);
                this.f6364e = templateResponse;
                this.f6365f = str;
                this.f6366g = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89055a(this.f6364e, this.f6365f, this.f6366g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f6363d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                TemplateComponent templateComponentM3796i = C1244b.m3796i(this.f6364e.getComponents(), this.f6365f);
                if (templateComponentM3796i != null) {
                    C1244b.m3791d(this.f6366g, C1244b.m3798k(templateComponentM3796i));
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89055a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC84087k0 abstractC84087k0, TemplateResponse templateResponse, String str, InterfaceC53449i1<List<TemplateComponent>> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f6359e = abstractC84087k0;
            this.f6360f = templateResponse;
            this.f6361g = str;
            this.f6362h = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f6359e, this.f6360f, this.f6361g, this.f6362h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f6358d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC84087k0 abstractC84087k0 = this.f6359e;
                C89055a c89055a = new C89055a(this.f6360f, this.f6361g, this.f6362h, null);
                this.f6358d = 1;
                if (C84078i.m264606g(abstractC84087k0, c89055a, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m3789b(@org.jetbrains.annotations.NotNull final com.p063eg.android.core.template.models.TemplateResponse r14, @org.jetbrains.annotations.NotNull final java.lang.String r15, xv3.AbstractC84087k0 r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, ? extends kotlin.jvm.functions.Function3<? super com.p063eg.android.core.template.models.TemplateComponent, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit>> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ak0.C1244b.m3789b(com.eg.android.core.template.models.TemplateResponse, java.lang.String, xv3.k0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final List<TemplateComponent> m3790c(InterfaceC53449i1<List<TemplateComponent>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: d */
    public static final void m3791d(InterfaceC53449i1<List<TemplateComponent>> interfaceC53449i1, List<TemplateComponent> list) {
        interfaceC53449i1.setValue(list);
    }

    /* renamed from: e */
    public static final Unit m3792e(TemplateResponse templateResponse, String str, AbstractC84087k0 abstractC84087k0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m3789b(templateResponse, str, abstractC84087k0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final TemplateComponent m3796i(List<TemplateComponent> list, String str) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            TemplateComponent templateComponentM3797j = m3797j((TemplateComponent) it.next(), str);
            if (templateComponentM3797j != null) {
                return templateComponentM3797j;
            }
        }
        return null;
    }

    /* renamed from: j */
    public static final TemplateComponent m3797j(TemplateComponent templateComponent, String str) {
        TemplateComponentMetadata metadata = templateComponent.getMetadata();
        if (Intrinsics.m123810e(metadata != null ? metadata.getId() : null, str)) {
            return templateComponent;
        }
        if (!templateComponent.getChildren().isEmpty()) {
            Iterator<T> it = templateComponent.getChildren().iterator();
            while (it.hasNext()) {
                TemplateComponent templateComponentM3797j = m3797j((TemplateComponent) it.next(), str);
                if (templateComponentM3797j != null) {
                    return templateComponentM3797j;
                }
            }
        }
        return null;
    }

    /* renamed from: k */
    public static final List<TemplateComponent> m3798k(TemplateComponent templateComponent) {
        ArrayList arrayList = new ArrayList();
        if (templateComponent.getChildren().isEmpty()) {
            arrayList.add(templateComponent);
        } else {
            Iterator<T> it = templateComponent.getChildren().iterator();
            while (it.hasNext()) {
                arrayList.addAll(m3798k((TemplateComponent) it.next()));
            }
        }
        return CollectionsKt.m123352q1(arrayList);
    }
}
