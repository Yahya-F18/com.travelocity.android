package com.expedia.bookings.engagement.google;

import android.net.Uri;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.engagement.google.images.GoogleEngageImageInformationRetriever;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationCard;
import p183dn.DestinationRecommendationCardImage;

/* compiled from: GoogleEngageMapper.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\nH\u0082@¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\nH\u0082@¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a*\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a*\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0086@¢\u0006\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/GoogleEngageMapper;", "", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "uriProvider", "Lcom/expedia/bookings/engagement/google/images/GoogleEngageImageInformationRetriever;", "imageInformationRetriever", "Lcom/expedia/bookings/engagement/google/GoogleEngageSourceAttacher;", "sourceAttacher", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/UriProvider;Lcom/expedia/bookings/engagement/google/images/GoogleEngageImageInformationRetriever;Lcom/expedia/bookings/engagement/google/GoogleEngageSourceAttacher;)V", "Ldn/n2;", "Lbl3/i;", "toGenericFeaturedEntity", "(Ldn/n2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbl3/b;", "toArticleEntity", "", "getImageUrl", "(Ldn/n2;)Ljava/lang/String;", "imageUrl", "Lbl3/j;", "getImageEntity", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "toUri", "(Ljava/lang/String;)Landroid/net/Uri;", "", "Lwm/i$h;", "toGenericFeaturedEntities", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toArticleEntities", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "Lcom/expedia/bookings/engagement/google/images/GoogleEngageImageInformationRetriever;", "Lcom/expedia/bookings/engagement/google/GoogleEngageSourceAttacher;", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class GoogleEngageMapper {
    public static final int $stable = 8;

    @NotNull
    private final GoogleEngageImageInformationRetriever imageInformationRetriever;

    @NotNull
    private final GoogleEngageSourceAttacher sourceAttacher;

    @NotNull
    private final UriProvider uriProvider;

    /* compiled from: GoogleEngageMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.GoogleEngageMapper", m123675f = "GoogleEngageMapper.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "getImageEntity")
    /* renamed from: com.expedia.bookings.engagement.google.GoogleEngageMapper$getImageEntity$1 */
    public static final class C111831 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C111831(Continuation<? super C111831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageMapper.this.getImageEntity(null, this);
        }
    }

    /* compiled from: GoogleEngageMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.GoogleEngageMapper", m123675f = "GoogleEngageMapper.kt", m123676l = {21}, m123677m = "toArticleEntities")
    /* renamed from: com.expedia.bookings.engagement.google.GoogleEngageMapper$toArticleEntities$1 */
    public static final class C111841 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C111841(Continuation<? super C111841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageMapper.this.toArticleEntities(null, this);
        }
    }

    /* compiled from: GoogleEngageMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.GoogleEngageMapper", m123675f = "GoogleEngageMapper.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "toArticleEntity")
    /* renamed from: com.expedia.bookings.engagement.google.GoogleEngageMapper$toArticleEntity$1 */
    public static final class C111851 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C111851(Continuation<? super C111851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageMapper.this.toArticleEntity(null, this);
        }
    }

    /* compiled from: GoogleEngageMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.GoogleEngageMapper", m123675f = "GoogleEngageMapper.kt", m123676l = {18}, m123677m = "toGenericFeaturedEntities")
    /* renamed from: com.expedia.bookings.engagement.google.GoogleEngageMapper$toGenericFeaturedEntities$1 */
    public static final class C111861 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C111861(Continuation<? super C111861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageMapper.this.toGenericFeaturedEntities(null, this);
        }
    }

    /* compiled from: GoogleEngageMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.GoogleEngageMapper", m123675f = "GoogleEngageMapper.kt", m123676l = {25}, m123677m = "toGenericFeaturedEntity")
    /* renamed from: com.expedia.bookings.engagement.google.GoogleEngageMapper$toGenericFeaturedEntity$1 */
    public static final class C111871 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C111871(Continuation<? super C111871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageMapper.this.toGenericFeaturedEntity(null, this);
        }
    }

    public GoogleEngageMapper(@NotNull UriProvider uriProvider, @NotNull GoogleEngageImageInformationRetriever imageInformationRetriever, @NotNull GoogleEngageSourceAttacher sourceAttacher) {
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        Intrinsics.checkNotNullParameter(imageInformationRetriever, "imageInformationRetriever");
        Intrinsics.checkNotNullParameter(sourceAttacher, "sourceAttacher");
        this.uriProvider = uriProvider;
        this.imageInformationRetriever = imageInformationRetriever;
        this.sourceAttacher = sourceAttacher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getImageEntity(java.lang.String r6, kotlin.coroutines.Continuation<? super bl3.C6714j> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.expedia.bookings.engagement.google.GoogleEngageMapper.C111831
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.bookings.engagement.google.GoogleEngageMapper$getImageEntity$1 r0 = (com.expedia.bookings.engagement.google.GoogleEngageMapper.C111831) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.GoogleEngageMapper$getImageEntity$1 r0 = new com.expedia.bookings.engagement.google.GoogleEngageMapper$getImageEntity$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            bl3.j$a r5 = (bl3.C6714j.a) r5
            kotlin.ResultKt.m122984b(r7)
            goto L5a
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.m122984b(r7)
            bl3.j$a r7 = new bl3.j$a
            r7.<init>()
            android.net.Uri r2 = r5.toUri(r6)
            bl3.j$a r7 = r7.m29098c(r2)
            java.lang.String r2 = "setImageUri(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r2)
            com.expedia.bookings.engagement.google.images.GoogleEngageImageInformationRetriever r5 = r5.imageInformationRetriever
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r5 = r5.getImageInformation(r6, r0)
            if (r5 != r1) goto L57
            return r1
        L57:
            r4 = r7
            r7 = r5
            r5 = r4
        L5a:
            com.expedia.bookings.engagement.google.images.GoogleEngageImageInformation r7 = (com.expedia.bookings.engagement.google.images.GoogleEngageImageInformation) r7
            if (r7 == 0) goto L6d
            int r6 = r7.getWidth()
            bl3.j$a r6 = r5.m29099d(r6)
            int r7 = r7.getHeight()
            r6.m29097b(r7)
        L6d:
            bl3.j r5 = r5.m29096a()
            java.lang.String r6 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.GoogleEngageMapper.getImageEntity(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final String getImageUrl(DestinationRecommendationCard destinationRecommendationCard) {
        DestinationRecommendationCardImage.Image image;
        DestinationRecommendationCardImage destinationRecommendationCardImage = destinationRecommendationCard.getMedia().getDestinationRecommendationCardMedia().getDestinationRecommendationCardImage();
        if (destinationRecommendationCardImage == null || (image = destinationRecommendationCardImage.getImage()) == null) {
            return null;
        }
        return image.getUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object toArticleEntity(p183dn.DestinationRecommendationCard r6, kotlin.coroutines.Continuation<? super bl3.C6705b> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.expedia.bookings.engagement.google.GoogleEngageMapper.C111851
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.bookings.engagement.google.GoogleEngageMapper$toArticleEntity$1 r0 = (com.expedia.bookings.engagement.google.GoogleEngageMapper.C111851) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.GoogleEngageMapper$toArticleEntity$1 r0 = new com.expedia.bookings.engagement.google.GoogleEngageMapper$toArticleEntity$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r5 = r0.L$1
            r6 = r5
            dn.n2 r6 = (p183dn.DestinationRecommendationCard) r6
            java.lang.Object r5 = r0.L$0
            com.expedia.bookings.engagement.google.GoogleEngageMapper r5 = (com.expedia.bookings.engagement.google.GoogleEngageMapper) r5
            kotlin.ResultKt.m122984b(r7)
            goto L52
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            kotlin.ResultKt.m122984b(r7)
            java.lang.String r7 = r5.getImageUrl(r6)
            if (r7 != 0) goto L45
            return r3
        L45:
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = r5.getImageEntity(r7, r0)
            if (r7 != r1) goto L52
            return r1
        L52:
            bl3.j r7 = (bl3.C6714j) r7
            dn.n2$h r0 = r6.getHeading()
            if (r0 == 0) goto La3
            dn.n3 r0 = r0.getDestinationRecommendationHeading()
            if (r0 != 0) goto L61
            goto La3
        L61:
            dn.n2$a r6 = r6.getAction()
            dn.o4 r6 = r6.getDestinationUILinkAction()
            dn.o4$b r6 = r6.getResource()
            java.lang.String r6 = r6.getValue()
            com.expedia.bookings.engagement.google.GoogleEngageSourceAttacher r1 = r5.sourceAttacher
            java.lang.String r6 = r1.attachCollectionsSourceParameter(r6)
            bl3.b$a r1 = new bl3.b$a
            r1.<init>()
            java.lang.String r2 = r0.getTitle()
            bl3.b$a r1 = r1.m29060e(r2)
            android.net.Uri r5 = r5.toUri(r6)
            bl3.b$a r5 = r1.m29058c(r5)
            bl3.b$a r5 = r5.m29056a(r7)
            java.lang.String r6 = "addPosterImage(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            java.lang.String r6 = r0.getSubTitle()
            if (r6 == 0) goto L9e
            r5.m29059d(r6)
        L9e:
            bl3.b r5 = r5.m29057b()
            return r5
        La3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.GoogleEngageMapper.toArticleEntity(dn.n2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object toGenericFeaturedEntity(p183dn.DestinationRecommendationCard r6, kotlin.coroutines.Continuation<? super bl3.C6713i> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.expedia.bookings.engagement.google.GoogleEngageMapper.C111871
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.bookings.engagement.google.GoogleEngageMapper$toGenericFeaturedEntity$1 r0 = (com.expedia.bookings.engagement.google.GoogleEngageMapper.C111871) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.GoogleEngageMapper$toGenericFeaturedEntity$1 r0 = new com.expedia.bookings.engagement.google.GoogleEngageMapper$toGenericFeaturedEntity$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r5 = r0.L$1
            r6 = r5
            dn.n2 r6 = (p183dn.DestinationRecommendationCard) r6
            java.lang.Object r5 = r0.L$0
            com.expedia.bookings.engagement.google.GoogleEngageMapper r5 = (com.expedia.bookings.engagement.google.GoogleEngageMapper) r5
            kotlin.ResultKt.m122984b(r7)
            goto L52
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            kotlin.ResultKt.m122984b(r7)
            java.lang.String r7 = r5.getImageUrl(r6)
            if (r7 != 0) goto L45
            return r3
        L45:
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = r5.getImageEntity(r7, r0)
            if (r7 != r1) goto L52
            return r1
        L52:
            bl3.j r7 = (bl3.C6714j) r7
            dn.n2$h r0 = r6.getHeading()
            if (r0 == 0) goto La3
            dn.n3 r0 = r0.getDestinationRecommendationHeading()
            if (r0 != 0) goto L61
            goto La3
        L61:
            dn.n2$a r6 = r6.getAction()
            dn.o4 r6 = r6.getDestinationUILinkAction()
            dn.o4$b r6 = r6.getResource()
            java.lang.String r6 = r6.getValue()
            com.expedia.bookings.engagement.google.GoogleEngageSourceAttacher r1 = r5.sourceAttacher
            java.lang.String r6 = r1.attachCollectionsSourceParameter(r6)
            bl3.i$a r1 = new bl3.i$a
            r1.<init>()
            java.lang.String r2 = r0.getTitle()
            bl3.i$a r1 = r1.m29088e(r2)
            android.net.Uri r5 = r5.toUri(r6)
            bl3.i$a r5 = r1.m29086c(r5)
            bl3.i$a r5 = r5.m29084a(r7)
            java.lang.String r6 = "addPosterImage(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            java.lang.String r6 = r0.getSubTitle()
            if (r6 == 0) goto L9e
            r5.m29087d(r6)
        L9e:
            bl3.i r5 = r5.m29085b()
            return r5
        La3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.GoogleEngageMapper.toGenericFeaturedEntity(dn.n2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Uri toUri(String str) {
        return this.uriProvider.parse(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0071 -> B:12:0x0037). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object toArticleEntities(@org.jetbrains.annotations.NotNull java.util.List<p709wm.DestinationTravelGuideRecommendationQuery.Card> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<bl3.C6705b>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.expedia.bookings.engagement.google.GoogleEngageMapper.C111841
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.bookings.engagement.google.GoogleEngageMapper$toArticleEntities$1 r0 = (com.expedia.bookings.engagement.google.GoogleEngageMapper.C111841) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.GoogleEngageMapper$toArticleEntities$1 r0 = new com.expedia.bookings.engagement.google.GoogleEngageMapper$toArticleEntities$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r5 = r0.L$2
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.L$1
            java.util.Collection r6 = (java.util.Collection) r6
            java.lang.Object r2 = r0.L$0
            com.expedia.bookings.engagement.google.GoogleEngageMapper r2 = (com.expedia.bookings.engagement.google.GoogleEngageMapper) r2
            kotlin.ResultKt.m122984b(r7)
            r4 = r0
            r0 = r6
            r6 = r2
        L37:
            r2 = r4
            goto L75
        L39:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L41:
            kotlin.ResultKt.m122984b(r7)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r6 = r6.iterator()
            r4 = r6
            r6 = r5
            r5 = r4
        L52:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L7f
            java.lang.Object r2 = r5.next()
            wm.i$h r2 = (p709wm.DestinationTravelGuideRecommendationQuery.Card) r2
            dn.n2 r2 = r2.getDestinationRecommendationCard()
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r2 = r6.toArticleEntity(r2, r0)
            if (r2 != r1) goto L71
            return r1
        L71:
            r4 = r0
            r0 = r7
            r7 = r2
            goto L37
        L75:
            bl3.b r7 = (bl3.C6705b) r7
            if (r7 == 0) goto L7c
            r0.add(r7)
        L7c:
            r7 = r0
            r0 = r2
            goto L52
        L7f:
            java.util.List r7 = (java.util.List) r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.GoogleEngageMapper.toArticleEntities(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0071 -> B:12:0x0037). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object toGenericFeaturedEntities(@org.jetbrains.annotations.NotNull java.util.List<p709wm.DestinationTravelGuideRecommendationQuery.Card> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<bl3.C6713i>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.expedia.bookings.engagement.google.GoogleEngageMapper.C111861
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.bookings.engagement.google.GoogleEngageMapper$toGenericFeaturedEntities$1 r0 = (com.expedia.bookings.engagement.google.GoogleEngageMapper.C111861) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.GoogleEngageMapper$toGenericFeaturedEntities$1 r0 = new com.expedia.bookings.engagement.google.GoogleEngageMapper$toGenericFeaturedEntities$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r5 = r0.L$2
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.L$1
            java.util.Collection r6 = (java.util.Collection) r6
            java.lang.Object r2 = r0.L$0
            com.expedia.bookings.engagement.google.GoogleEngageMapper r2 = (com.expedia.bookings.engagement.google.GoogleEngageMapper) r2
            kotlin.ResultKt.m122984b(r7)
            r4 = r0
            r0 = r6
            r6 = r2
        L37:
            r2 = r4
            goto L75
        L39:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L41:
            kotlin.ResultKt.m122984b(r7)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r6 = r6.iterator()
            r4 = r6
            r6 = r5
            r5 = r4
        L52:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L7f
            java.lang.Object r2 = r5.next()
            wm.i$h r2 = (p709wm.DestinationTravelGuideRecommendationQuery.Card) r2
            dn.n2 r2 = r2.getDestinationRecommendationCard()
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r2 = r6.toGenericFeaturedEntity(r2, r0)
            if (r2 != r1) goto L71
            return r1
        L71:
            r4 = r0
            r0 = r7
            r7 = r2
            goto L37
        L75:
            bl3.i r7 = (bl3.C6713i) r7
            if (r7 == 0) goto L7c
            r0.add(r7)
        L7c:
            r7 = r0
            r0 = r2
            goto L52
        L7f:
            java.util.List r7 = (java.util.List) r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.GoogleEngageMapper.toGenericFeaturedEntities(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
