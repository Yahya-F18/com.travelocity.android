package com.expedia.template;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.template.ShoppingScreenTemplateState;
import com.p063eg.android.core.template.models.TemplateComponent;
import com.p063eg.android.core.template.models.TemplateRequestInput;
import com.p063eg.android.core.template.models.TemplateResponse;
import com.p063eg.android.core.template.models.TemplateState;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ProductIdentifierInput;
import org.jetbrains.annotations.NotNull;
import xj0.C83040c;
import xj0.EnumC83038a;
import xj0.InterfaceC83041d;

/* compiled from: ShoppingTemplateProvider.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Lcom/expedia/template/ShoppingTemplateProvider;", "Lcom/expedia/template/ShoppingScreenTemplateState;", "T", "", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", CarConstants.KEY_LINE_OF_BUSINESS, "", "templateId", "Lcom/eg/android/core/template/models/TemplateRequestInput;", "getTemplateInputRequest", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Ljava/lang/String;)Lcom/eg/android/core/template/models/TemplateRequestInput;", "Lcom/eg/android/core/template/models/TemplateResponse;", ReqResponseLog.KEY_RESPONSE, "getScreenTemplateState", "(Lcom/eg/android/core/template/models/TemplateResponse;)Lcom/expedia/template/ShoppingScreenTemplateState;", "layoutIdentifier", "templateResponse", "", "Lcom/eg/android/core/template/models/TemplateComponent;", "getTemplateComponents", "(Ljava/lang/String;Lcom/eg/android/core/template/models/TemplateResponse;)Ljava/util/List;", "Lmd0/jx2;", "productIdentifier", "Law3/i;", "Lcom/eg/android/core/template/models/TemplateState;", "getOfflineTemplateState", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Lmd0/jx2;Ljava/lang/String;)Law3/i;", "getRemoteTemplateState", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;)Law3/i;", "productIdentifierInput", "fetchPageLayoutDetails", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Lmd0/jx2;)Law3/i;", "Lxj0/d;", "getTemplateDataProvider", "()Lxj0/d;", "templateDataProvider", "Lxj0/c;", "getStaticTemplateDataSource", "()Lxj0/c;", "staticTemplateDataSource", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface ShoppingTemplateProvider<T extends ShoppingScreenTemplateState> {

    /* compiled from: ShoppingTemplateProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class DefaultImpls {
        @NotNull
        public static <T extends ShoppingScreenTemplateState> InterfaceC5604i<TemplateState> fetchPageLayoutDetails(@NotNull ShoppingTemplateProvider<T> shoppingTemplateProvider, @NotNull LineOfBusiness lineOfBusiness, @NotNull ProductIdentifierInput productIdentifierInput) {
            Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
            Intrinsics.checkNotNullParameter(productIdentifierInput, "productIdentifierInput");
            return C5608k.m25650A();
        }

        @NotNull
        public static <T extends ShoppingScreenTemplateState> InterfaceC5604i<TemplateState> getOfflineTemplateState(@NotNull ShoppingTemplateProvider<T> shoppingTemplateProvider, @NotNull LineOfBusiness lineOfBusiness, @NotNull ProductIdentifierInput productIdentifier, String str) {
            Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
            Intrinsics.checkNotNullParameter(productIdentifier, "productIdentifier");
            return C5608k.m25659J(new C179971(shoppingTemplateProvider, lineOfBusiness, str, null));
        }

        @NotNull
        public static <T extends ShoppingScreenTemplateState> InterfaceC5604i<TemplateState> getRemoteTemplateState(@NotNull ShoppingTemplateProvider<T> shoppingTemplateProvider, @NotNull LineOfBusiness lineOfBusiness) {
            InterfaceC5604i<TemplateState> interfaceC5604iM262182a;
            Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
            TemplateRequestInput templateInputRequest = shoppingTemplateProvider.getTemplateInputRequest(lineOfBusiness, "");
            return (templateInputRequest == null || (interfaceC5604iM262182a = InterfaceC83041d.a.m262182a(shoppingTemplateProvider.getTemplateDataProvider(), EnumC83038a.f342674d, templateInputRequest, null, 4, null)) == null) ? C5608k.m25661L(new TemplateState.Error(null, null, null, 0, null, 31, null)) : interfaceC5604iM262182a;
        }

        @NotNull
        public static <T extends ShoppingScreenTemplateState> List<TemplateComponent> getTemplateComponents(@NotNull ShoppingTemplateProvider<T> shoppingTemplateProvider, @NotNull String layoutIdentifier, @NotNull TemplateResponse templateResponse) {
            Object next;
            List<TemplateComponent> children;
            Intrinsics.checkNotNullParameter(layoutIdentifier, "layoutIdentifier");
            Intrinsics.checkNotNullParameter(templateResponse, "templateResponse");
            Iterator<T> it = templateResponse.getComponents().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((TemplateComponent) next).getType(), layoutIdentifier)) {
                    break;
                }
            }
            TemplateComponent templateComponent = (TemplateComponent) next;
            return (templateComponent == null || (children = templateComponent.getChildren()) == null) ? C41063f.m123527n() : children;
        }
    }

    /* compiled from: ShoppingTemplateProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "Lcom/eg/android/core/template/models/TemplateState;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.template.ShoppingTemplateProvider$getOfflineTemplateState$1", m123675f = "ShoppingTemplateProvider.kt", m123676l = {81, 81}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.template.ShoppingTemplateProvider$getOfflineTemplateState$1 */
    public static final class C179971 extends SuspendLambda implements Function2<InterfaceC5606j<? super TemplateState>, Continuation<? super Unit>, Object> {
        final /* synthetic */ LineOfBusiness $lineOfBusiness;
        final /* synthetic */ String $templateId;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ShoppingTemplateProvider<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C179971(ShoppingTemplateProvider<T> shoppingTemplateProvider, LineOfBusiness lineOfBusiness, String str, Continuation<? super C179971> continuation) {
            super(2, continuation);
            this.this$0 = shoppingTemplateProvider;
            this.$lineOfBusiness = lineOfBusiness;
            this.$templateId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C179971 c179971 = new C179971(this.this$0, this.$lineOfBusiness, this.$templateId, continuation);
            c179971.L$0 = obj;
            return c179971;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super TemplateState> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C179971) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
        
            if (r1.emit(r10, r9) == r0) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r10)
                goto L75
            L12:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1a:
                java.lang.Object r1 = r9.L$0
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r10)
                goto L55
            L22:
                kotlin.ResultKt.m122984b(r10)
                java.lang.Object r10 = r9.L$0
                r1 = r10
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                com.expedia.template.ShoppingTemplateProvider<T extends com.expedia.template.ShoppingScreenTemplateState> r10 = r9.this$0
                com.expedia.bookings.platformfeatures.LineOfBusiness r4 = r9.$lineOfBusiness
                java.lang.String r5 = r9.$templateId
                if (r5 != 0) goto L34
                java.lang.String r5 = ""
            L34:
                com.eg.android.core.template.models.TemplateRequestInput r10 = r10.getTemplateInputRequest(r4, r5)
                if (r10 == 0) goto L65
                com.expedia.template.ShoppingTemplateProvider<T extends com.expedia.template.ShoppingScreenTemplateState> r4 = r9.this$0
                java.lang.Integer r10 = r10.getFallbackTemplate()
                if (r10 == 0) goto L75
                int r10 = r10.intValue()
                xj0.c r4 = r4.getStaticTemplateDataSource()
                r9.L$0 = r1
                r9.label = r3
                java.lang.Object r10 = r4.m262179c(r10, r9)
                if (r10 != r0) goto L55
                goto L64
            L55:
                com.eg.android.core.template.models.TemplateState r10 = (com.p063eg.android.core.template.models.TemplateState) r10
                if (r10 == 0) goto L75
                r3 = 0
                r9.L$0 = r3
                r9.label = r2
                java.lang.Object r9 = r1.emit(r10, r9)
                if (r9 != r0) goto L75
            L64:
                return r0
            L65:
                com.eg.android.core.template.models.TemplateState$Error r1 = new com.eg.android.core.template.models.TemplateState$Error
                r7 = 31
                r8 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                aw3.C5608k.m25661L(r1)
            L75:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.template.ShoppingTemplateProvider.C179971.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @NotNull
    InterfaceC5604i<TemplateState> fetchPageLayoutDetails(@NotNull LineOfBusiness lineOfBusiness, @NotNull ProductIdentifierInput productIdentifierInput);

    @NotNull
    InterfaceC5604i<TemplateState> getOfflineTemplateState(@NotNull LineOfBusiness lineOfBusiness, @NotNull ProductIdentifierInput productIdentifier, String templateId);

    @NotNull
    InterfaceC5604i<TemplateState> getRemoteTemplateState(@NotNull LineOfBusiness lineOfBusiness);

    @NotNull
    T getScreenTemplateState(@NotNull TemplateResponse response);

    @NotNull
    C83040c getStaticTemplateDataSource();

    @NotNull
    List<TemplateComponent> getTemplateComponents(@NotNull String layoutIdentifier, @NotNull TemplateResponse templateResponse);

    @NotNull
    InterfaceC83041d getTemplateDataProvider();

    TemplateRequestInput getTemplateInputRequest(@NotNull LineOfBusiness lineOfBusiness, @NotNull String templateId);
}
