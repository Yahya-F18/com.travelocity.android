package com.expedia.bookings.template;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.services.template.TemplateOfflineDataSource;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TemplateOfflineDataSourceImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/template/TemplateOfflineDataSourceImpl;", "Lcom/expedia/bookings/services/template/TemplateOfflineDataSource;", "Lcom/expedia/bookings/template/TemplateDao;", "dao", "<init>", "(Lcom/expedia/bookings/template/TemplateDao;)V", "", "uri", "destination", "expUserId", "Lcom/expedia/bookings/data/template/Template;", "template", "", "saveTemplate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/template/Template;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/i;", "loadTemplate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Law3/i;", "fetchTemplate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/data/template/Template;", "Lcom/expedia/bookings/template/TemplateDao;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TemplateOfflineDataSourceImpl implements TemplateOfflineDataSource {
    public static final int $stable = 8;

    @NotNull
    private final TemplateDao dao;

    public TemplateOfflineDataSourceImpl(@NotNull TemplateDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        this.dao = dao;
    }

    @Override // com.expedia.bookings.services.template.TemplateOfflineDataSource
    public Template fetchTemplate(@NotNull String uri, @NotNull String destination, @NotNull String expUserId) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        TemplateEntity template = this.dao.readTemplate(uri, destination, expUserId);
        if (template != null) {
            return template.getTemplate();
        }
        return null;
    }

    @Override // com.expedia.bookings.services.template.TemplateOfflineDataSource
    @NotNull
    public InterfaceC5604i<Template> loadTemplate(@NotNull String uri, @NotNull String destination, @NotNull String expUserId) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        final InterfaceC5604i<TemplateEntity> interfaceC5604iLoadTemplate = this.dao.loadTemplate(uri, destination, expUserId);
        return C5608k.m25707t(new InterfaceC5604i<Template>() { // from class: com.expedia.bookings.template.TemplateOfflineDataSourceImpl$loadTemplate$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.template.TemplateOfflineDataSourceImpl$loadTemplate$$inlined$map$1$2 */
            public static final class C127622<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.template.TemplateOfflineDataSourceImpl$loadTemplate$$inlined$map$1$2", m123675f = "TemplateOfflineDataSourceImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.template.TemplateOfflineDataSourceImpl$loadTemplate$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C127622.this.emit(null, this);
                    }
                }

                public C127622(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.template.TemplateOfflineDataSourceImpl$loadTemplate$$inlined$map$1.C127622.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.template.TemplateOfflineDataSourceImpl$loadTemplate$$inlined$map$1$2$1 r0 = (com.expedia.bookings.template.TemplateOfflineDataSourceImpl$loadTemplate$$inlined$map$1.C127622.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.template.TemplateOfflineDataSourceImpl$loadTemplate$$inlined$map$1$2$1 r0 = new com.expedia.bookings.template.TemplateOfflineDataSourceImpl$loadTemplate$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.template.TemplateEntity r5 = (com.expedia.bookings.template.TemplateEntity) r5
                        if (r5 == 0) goto L3f
                        com.expedia.bookings.data.template.Template r5 = r5.getTemplate()
                        goto L40
                    L3f:
                        r5 = 0
                    L40:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.template.TemplateOfflineDataSourceImpl$loadTemplate$$inlined$map$1.C127622.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super Template> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iLoadTemplate.collect(new C127622(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.services.template.TemplateOfflineDataSource
    public Object saveTemplate(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Template template, @NotNull Continuation<? super Unit> continuation) {
        Object objSaveTemplate = this.dao.saveTemplate(new TemplateEntity(str, str2, str3, template), continuation);
        return objSaveTemplate == C23268a.m68194g() ? objSaveTemplate : Unit.f159932a;
    }
}
