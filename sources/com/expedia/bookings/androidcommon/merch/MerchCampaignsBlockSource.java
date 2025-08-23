package com.expedia.bookings.androidcommon.merch;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.template.block.BlockSource;
import com.expedia.bookings.androidcommon.template.context.TemplateScreenContext;
import com.expedia.bookings.data.template.BlockInfo;
import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.merch.CampaignRecommendationsQueryParams;
import com.expedia.bookings.services.repo.EGResultRepo;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchCampaignsBlockSource.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B8\b\u0007\u0012\u001d\u0010\b\u001a\u0019\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0002\b\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00160\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R+\u0010\b\u001a\u0019\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0002\b\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001aR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/merch/MerchCampaignsBlockSource;", "Lcom/expedia/bookings/androidcommon/template/block/BlockSource;", "Lcom/expedia/bookings/androidcommon/merch/MerchCampaignsBlock;", "Lcom/expedia/bookings/services/repo/EGResultRepo;", "Lcom/expedia/bookings/services/merch/CampaignRecommendationsQueryParams;", "", "Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "Lkotlin/jvm/JvmSuppressWildcards;", "repo", "Lcom/expedia/bookings/androidcommon/merch/MerchItemFactory;", "merchItemFactory", "Lcom/expedia/bookings/androidcommon/merch/MerchStorefrontHelper;", "merchStorefrontHelper", "<init>", "(Lcom/expedia/bookings/services/repo/EGResultRepo;Lcom/expedia/bookings/androidcommon/merch/MerchItemFactory;Lcom/expedia/bookings/androidcommon/merch/MerchStorefrontHelper;)V", "Lcom/expedia/bookings/data/template/BlockInfo;", "info", "Lcom/expedia/bookings/androidcommon/template/context/TemplateScreenContext;", "context", "", "forceFetch", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "load", "(Lcom/expedia/bookings/data/template/BlockInfo;Lcom/expedia/bookings/androidcommon/template/context/TemplateScreenContext;Z)Law3/i;", "Lcom/expedia/bookings/services/repo/EGResultRepo;", "Lcom/expedia/bookings/androidcommon/merch/MerchItemFactory;", "Lcom/expedia/bookings/androidcommon/merch/MerchStorefrontHelper;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MerchCampaignsBlockSource implements BlockSource<MerchCampaignsBlock> {
    public static final int $stable = 8;

    @NotNull
    private final MerchItemFactory merchItemFactory;

    @NotNull
    private final MerchStorefrontHelper merchStorefrontHelper;

    @NotNull
    private final EGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>> repo;

    public MerchCampaignsBlockSource(@NotNull EGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>> repo, @NotNull MerchItemFactory merchItemFactory, @NotNull MerchStorefrontHelper merchStorefrontHelper) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(merchItemFactory, "merchItemFactory");
        Intrinsics.checkNotNullParameter(merchStorefrontHelper, "merchStorefrontHelper");
        this.repo = repo;
        this.merchItemFactory = merchItemFactory;
        this.merchStorefrontHelper = merchStorefrontHelper;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.BlockSource
    @NotNull
    public InterfaceC5604i<EGResult<MerchCampaignsBlock>> load(@NotNull final BlockInfo info, TemplateScreenContext context, boolean forceFetch) {
        Intrinsics.checkNotNullParameter(info, "info");
        final InterfaceC5604i<EGResult<List<MerchandisingCampaign>>> interfaceC5604iLoad = this.repo.load(new CampaignRecommendationsQueryParams(2, null, null, 6, null));
        return C5608k.m25707t(new InterfaceC5604i<EGResult<? extends MerchCampaignsBlock>>() { // from class: com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockSource$load$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockSource$load$$inlined$map$1$2 */
            public static final class C103622<T> implements InterfaceC5606j {
                final /* synthetic */ BlockInfo $info$inlined;
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ MerchCampaignsBlockSource this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockSource$load$$inlined$map$1$2", m123675f = "MerchCampaignsBlockSource.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockSource$load$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C103622.this.emit(null, this);
                    }
                }

                public C103622(InterfaceC5606j interfaceC5606j, BlockInfo blockInfo, MerchCampaignsBlockSource merchCampaignsBlockSource) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.$info$inlined = blockInfo;
                    this.this$0 = merchCampaignsBlockSource;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
                    /*
                        r11 = this;
                        boolean r0 = r13 instanceof com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockSource$load$$inlined$map$1.C103622.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r13
                        com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockSource$load$$inlined$map$1$2$1 r0 = (com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockSource$load$$inlined$map$1.C103622.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockSource$load$$inlined$map$1$2$1 r0 = new com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockSource$load$$inlined$map$1$2$1
                        r0.<init>(r13)
                    L18:
                        java.lang.Object r13 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.m122984b(r13)
                        goto La3
                    L2a:
                        java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                        java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                        r11.<init>(r12)
                        throw r11
                    L32:
                        kotlin.ResultKt.m122984b(r13)
                        aw3.j r13 = r11.$this_unsafeFlow
                        com.expedia.bookings.platformfeatures.result.EGResult r12 = (com.expedia.bookings.platformfeatures.result.EGResult) r12
                        java.lang.Object r2 = r12.getData()
                        java.util.List r2 = (java.util.List) r2
                        r4 = 0
                        if (r2 == 0) goto L77
                        java.lang.Iterable r2 = (java.lang.Iterable) r2
                        java.util.ArrayList r5 = new java.util.ArrayList
                        r6 = 10
                        int r6 = kotlin.collections.C41064g.m123540y(r2, r6)
                        r5.<init>(r6)
                        java.util.Iterator r2 = r2.iterator()
                        r6 = 0
                        r7 = r6
                    L55:
                        boolean r8 = r2.hasNext()
                        if (r8 == 0) goto L78
                        java.lang.Object r8 = r2.next()
                        int r9 = r7 + 1
                        if (r7 >= 0) goto L66
                        kotlin.collections.C41063f.m123537x()
                    L66:
                        com.expedia.bookings.merchandising.data.MerchandisingCampaign r8 = (com.expedia.bookings.merchandising.data.MerchandisingCampaign) r8
                        com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockSource r10 = r11.this$0
                        com.expedia.bookings.androidcommon.merch.MerchItemFactory r10 = com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockSource.access$getMerchItemFactory$p(r10)
                        com.expedia.bookings.androidcommon.uilistitem.MerchItem r7 = r10.createMerchItem(r8, r6, r7)
                        r5.add(r7)
                        r7 = r9
                        goto L55
                    L77:
                        r5 = r4
                    L78:
                        if (r5 == 0) goto L96
                        boolean r2 = r5.isEmpty()
                        if (r2 == 0) goto L81
                        goto L96
                    L81:
                        com.expedia.bookings.androidcommon.merch.MerchCampaignsBlock r4 = new com.expedia.bookings.androidcommon.merch.MerchCampaignsBlock
                        com.expedia.bookings.data.template.BlockInfo r2 = r11.$info$inlined
                        java.lang.String r2 = r2.getId()
                        com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockSource r11 = r11.this$0
                        com.expedia.bookings.androidcommon.merch.MerchStorefrontHelper r11 = com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockSource.access$getMerchStorefrontHelper$p(r11)
                        java.lang.String r11 = r11.sectionTitle()
                        r4.<init>(r2, r11, r5)
                    L96:
                        com.expedia.bookings.platformfeatures.result.EGResult r11 = r12.transferData(r4)
                        r0.label = r3
                        java.lang.Object r11 = r13.emit(r11, r0)
                        if (r11 != r1) goto La3
                        return r1
                    La3:
                        kotlin.Unit r11 = kotlin.Unit.f159932a
                        return r11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockSource$load$$inlined$map$1.C103622.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends MerchCampaignsBlock>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoad.collect(new C103622(interfaceC5606j, info, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }
}
