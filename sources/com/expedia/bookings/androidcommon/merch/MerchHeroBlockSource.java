package com.expedia.bookings.androidcommon.merch;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.template.block.BlockSource;
import com.expedia.bookings.androidcommon.template.context.TemplateScreenContext;
import com.expedia.bookings.androidcommon.uilistitem.MerchItem;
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

/* compiled from: MerchHeroBlockSource.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B0\b\u0007\u0012\u001d\u0010\b\u001a\u0019\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0002\b\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00140\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R+\u0010\b\u001a\u0019\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0002\b\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/merch/MerchHeroBlockSource;", "Lcom/expedia/bookings/androidcommon/template/block/BlockSource;", "Lcom/expedia/bookings/androidcommon/uilistitem/MerchItem;", "Lcom/expedia/bookings/services/repo/EGResultRepo;", "Lcom/expedia/bookings/services/merch/CampaignRecommendationsQueryParams;", "", "Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "Lkotlin/jvm/JvmSuppressWildcards;", "repo", "Lcom/expedia/bookings/androidcommon/merch/MerchItemFactory;", "merchItemFactory", "<init>", "(Lcom/expedia/bookings/services/repo/EGResultRepo;Lcom/expedia/bookings/androidcommon/merch/MerchItemFactory;)V", "Lcom/expedia/bookings/data/template/BlockInfo;", "info", "Lcom/expedia/bookings/androidcommon/template/context/TemplateScreenContext;", "context", "", "forceFetch", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "load", "(Lcom/expedia/bookings/data/template/BlockInfo;Lcom/expedia/bookings/androidcommon/template/context/TemplateScreenContext;Z)Law3/i;", "Lcom/expedia/bookings/services/repo/EGResultRepo;", "Lcom/expedia/bookings/androidcommon/merch/MerchItemFactory;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MerchHeroBlockSource implements BlockSource<MerchItem> {
    public static final int $stable = 8;

    @NotNull
    private final MerchItemFactory merchItemFactory;

    @NotNull
    private final EGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>> repo;

    public MerchHeroBlockSource(@NotNull EGResultRepo<CampaignRecommendationsQueryParams, List<MerchandisingCampaign>> repo, @NotNull MerchItemFactory merchItemFactory) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(merchItemFactory, "merchItemFactory");
        this.repo = repo;
        this.merchItemFactory = merchItemFactory;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.BlockSource
    @NotNull
    public InterfaceC5604i<EGResult<MerchItem>> load(@NotNull BlockInfo info, TemplateScreenContext context, boolean forceFetch) {
        Intrinsics.checkNotNullParameter(info, "info");
        final InterfaceC5604i<EGResult<List<MerchandisingCampaign>>> interfaceC5604iLoad = this.repo.load(new CampaignRecommendationsQueryParams(1, "hero", null, 4, null));
        return C5608k.m25707t(new InterfaceC5604i<EGResult<? extends MerchItem>>() { // from class: com.expedia.bookings.androidcommon.merch.MerchHeroBlockSource$load$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.androidcommon.merch.MerchHeroBlockSource$load$$inlined$map$1$2 */
            public static final class C103642<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;
                final /* synthetic */ MerchHeroBlockSource this$0;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.merch.MerchHeroBlockSource$load$$inlined$map$1$2", m123675f = "MerchHeroBlockSource.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.androidcommon.merch.MerchHeroBlockSource$load$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C103642.this.emit(null, this);
                    }
                }

                public C103642(InterfaceC5606j interfaceC5606j, MerchHeroBlockSource merchHeroBlockSource) {
                    this.$this_unsafeFlow = interfaceC5606j;
                    this.this$0 = merchHeroBlockSource;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.expedia.bookings.androidcommon.merch.MerchHeroBlockSource$load$$inlined$map$1.C103642.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.expedia.bookings.androidcommon.merch.MerchHeroBlockSource$load$$inlined$map$1$2$1 r0 = (com.expedia.bookings.androidcommon.merch.MerchHeroBlockSource$load$$inlined$map$1.C103642.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.androidcommon.merch.MerchHeroBlockSource$load$$inlined$map$1$2$1 r0 = new com.expedia.bookings.androidcommon.merch.MerchHeroBlockSource$load$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r7)
                        goto L62
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.m122984b(r7)
                        aw3.j r7 = r5.$this_unsafeFlow
                        com.expedia.bookings.platformfeatures.result.EGResult r6 = (com.expedia.bookings.platformfeatures.result.EGResult) r6
                        java.lang.Object r2 = r6.getData()
                        java.util.List r2 = (java.util.List) r2
                        if (r2 == 0) goto L54
                        java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r2)
                        com.expedia.bookings.merchandising.data.MerchandisingCampaign r2 = (com.expedia.bookings.merchandising.data.MerchandisingCampaign) r2
                        if (r2 == 0) goto L54
                        com.expedia.bookings.androidcommon.merch.MerchHeroBlockSource r5 = r5.this$0
                        com.expedia.bookings.androidcommon.merch.MerchItemFactory r5 = com.expedia.bookings.androidcommon.merch.MerchHeroBlockSource.access$getMerchItemFactory$p(r5)
                        r4 = 0
                        com.expedia.bookings.androidcommon.uilistitem.MerchItem r5 = r5.createMerchItem(r2, r3, r4)
                        goto L55
                    L54:
                        r5 = 0
                    L55:
                        com.expedia.bookings.platformfeatures.result.EGResult r5 = r6.transferData(r5)
                        r0.label = r3
                        java.lang.Object r5 = r7.emit(r5, r0)
                        if (r5 != r1) goto L62
                        return r1
                    L62:
                        kotlin.Unit r5 = kotlin.Unit.f159932a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.merch.MerchHeroBlockSource$load$$inlined$map$1.C103642.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super EGResult<? extends MerchItem>> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoad.collect(new C103642(interfaceC5606j, this), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }
}
