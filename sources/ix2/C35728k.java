package ix2;

import cg1.Experience;
import cg1.VirtualAgent;
import cg1.VirtualAgentEndChatSubmitted;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import dg1.ErrorListItem;
import dg1.VirtualAgent;
import dg1.VirtualAgentErrorBannerPresented;
import dv0.AdditionalContext;
import dv0.AttachmentFileDownloadFailed;
import dv0.UserInterface;
import dv0.VirtualAgent;
import eg1.VirtualAgent;
import eg1.VirtualAgentOpenedFailed;
import ev0.AttachmentFileDownloadSubmitted;
import ev0.VirtualAgent;
import fv0.AttachmentFileDownloadSucceeded;
import fv0.VirtualAgent;
import gg1.VirtualAgent;
import gg1.VirtualAgentQuickReplyPresented;
import gv0.AttachmentFilePreviewSelected;
import gv0.VirtualAgent;
import hg1.VirtualAgent;
import hg1.VirtualAgentQuickReplySelected;
import hv0.AttachmentFileUploadFailed;
import hv0.VirtualAgent;
import ig1.VirtualAgent;
import ig1.VirtualAgentReconnectSelected;
import iv0.AttachmentFileUploadSucceeded;
import iv0.VirtualAgent;
import ix2.AbstractC35723f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ConversationContextInput;
import md0.g50;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacClickstream.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\fJ\u001f\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\fJ\u001f\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\fJ\u001f\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\fJ\u001f\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\fJ\u001f\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\fJ\u001f\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\fJ\u001f\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\fJ\u001f\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lix2/k;", "", "Lmd0/x40;", "conversationContextInput", "<init>", "(Lmd0/x40;)V", "Lix2/b;", "clientSideAttributes", "", "pageName", "Lcom/eg/clickstream/schema_v5/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lix2/b;Ljava/lang/String;)Lcom/eg/clickstream/schema_v5/Event;", "i", "h", "m", "(Ljava/lang/String;)Lcom/eg/clickstream/schema_v5/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "d", "j", "g", "k", "l", "b", "Lmd0/x40;", "getConversationContextInput", "()Lmd0/x40;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ix2.k */
/* loaded from: classes2.dex */
public final class C35728k {

    /* renamed from: a, reason: from kotlin metadata */
    public final ConversationContextInput conversationContextInput;

    public C35728k(ConversationContextInput conversationContextInput) {
        this.conversationContextInput = conversationContextInput;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.p063eg.clickstream.schema_v5.Event m106891a(@org.jetbrains.annotations.NotNull ix2.ClientSideAttributes r12, @org.jetbrains.annotations.NotNull java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ix2.C35728k.m106891a(ix2.b, java.lang.String):com.eg.clickstream.schema_v5.Event");
    }

    /* renamed from: b */
    public final Event m106892b(@NotNull ClientSideAttributes clientSideAttributes, @NotNull String pageName) {
        AbstractC46506w0<g50> abstractC46506w0M162107f;
        g50 g50VarM146515a;
        AbstractC46506w0<String> abstractC46506w0M162106e;
        Intrinsics.checkNotNullParameter(clientSideAttributes, "clientSideAttributes");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        cg1.Event eventM33477a = cg1.Event.INSTANCE.m33478a().m33477a();
        Experience experienceM33479a = Experience.INSTANCE.m33480a(pageName).m33479a();
        VirtualAgent.a aVarM33485a = VirtualAgent.INSTANCE.m33485a();
        ConversationContextInput conversationContextInput = this.conversationContextInput;
        String rawValue = null;
        VirtualAgent.a aVarM33482b = aVarM33485a.m33482b((conversationContextInput == null || (abstractC46506w0M162106e = conversationContextInput.m162106e()) == null) ? null : abstractC46506w0M162106e.m146515a());
        ConversationContextInput conversationContextInput2 = this.conversationContextInput;
        if (conversationContextInput2 != null && (abstractC46506w0M162107f = conversationContextInput2.m162107f()) != null && (g50VarM146515a = abstractC46506w0M162107f.m146515a()) != null) {
            rawValue = g50VarM146515a.getRawValue();
        }
        return VirtualAgentEndChatSubmitted.INSTANCE.m33488a(eventM33477a, experienceM33479a).m33487b(aVarM33482b.m33483c(rawValue).m33484d(clientSideAttributes.getMessageId()).m33481a()).m33486a();
    }

    /* renamed from: c */
    public final Event m106893c(@NotNull ClientSideAttributes clientSideAttributes, @NotNull String pageName) {
        List listM123527n;
        AbstractC46506w0<g50> abstractC46506w0M162107f;
        g50 g50VarM146515a;
        AbstractC46506w0<String> abstractC46506w0M162106e;
        Intrinsics.checkNotNullParameter(clientSideAttributes, "clientSideAttributes");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Map<String, AbstractC35723f> mapM106868c = clientSideAttributes.m106868c();
        String rawValue = null;
        Set<String> setKeySet = mapM106868c != null ? mapM106868c.keySet() : null;
        if (setKeySet != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                AbstractC35723f abstractC35723f = clientSideAttributes.m106868c().get((String) it.next());
                AbstractC35723f.ErrorList errorList = abstractC35723f instanceof AbstractC35723f.ErrorList ? (AbstractC35723f.ErrorList) abstractC35723f : null;
                List<Errors> listM106881b = errorList != null ? errorList.m106881b() : null;
                if (listM106881b != null) {
                    arrayList.add(listM106881b);
                }
            }
            listM123527n = C41064g.m123538A(arrayList);
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list = listM123527n;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            arrayList2.add(ErrorListItem.INSTANCE.m63855a().m63854b(((Errors) it4.next()).getDescription()).m63853a());
        }
        ErrorListItem[] errorListItemArr = (ErrorListItem[]) arrayList2.toArray(new ErrorListItem[0]);
        dg1.Event eventM63857a = dg1.Event.INSTANCE.m63858a().m63857a();
        dg1.Experience experienceM63859a = dg1.Experience.INSTANCE.m63860a(pageName).m63859a();
        VirtualAgent.a aVarM63864a = dg1.VirtualAgent.INSTANCE.m63864a();
        ConversationContextInput conversationContextInput = this.conversationContextInput;
        VirtualAgent.a aVarM63862b = aVarM63864a.m63862b((conversationContextInput == null || (abstractC46506w0M162106e = conversationContextInput.m162106e()) == null) ? null : abstractC46506w0M162106e.m146515a());
        ConversationContextInput conversationContextInput2 = this.conversationContextInput;
        if (conversationContextInput2 != null && (abstractC46506w0M162107f = conversationContextInput2.m162107f()) != null && (g50VarM146515a = abstractC46506w0M162107f.m146515a()) != null) {
            rawValue = g50VarM146515a.getRawValue();
        }
        return VirtualAgentErrorBannerPresented.INSTANCE.m63868a(eventM63857a, experienceM63859a).m63867c(aVarM63862b.m63863c(rawValue).m63861a()).m63866b(errorListItemArr).m63865a();
    }

    /* renamed from: d */
    public final Event m106894d(@NotNull ClientSideAttributes clientSideAttributes, @NotNull String pageName) {
        String str;
        List listM123527n;
        AbstractC46506w0<g50> abstractC46506w0M162107f;
        g50 g50VarM146515a;
        AbstractC46506w0<String> abstractC46506w0M162106e;
        Intrinsics.checkNotNullParameter(clientSideAttributes, "clientSideAttributes");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Map<String, AbstractC35723f> mapM106868c = clientSideAttributes.m106868c();
        String rawValue = null;
        Set<String> setKeySet = mapM106868c != null ? mapM106868c.keySet() : null;
        if (setKeySet != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                AbstractC35723f abstractC35723f = clientSideAttributes.m106868c().get((String) it.next());
                AbstractC35723f.AttachmentFile attachmentFile = abstractC35723f instanceof AbstractC35723f.AttachmentFile ? (AbstractC35723f.AttachmentFile) abstractC35723f : null;
                String name = attachmentFile != null ? attachmentFile.getName() : null;
                if (name != null) {
                    arrayList.add(name);
                }
            }
            str = (String) CollectionsKt.firstOrNull(arrayList);
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        if (setKeySet != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it4 = setKeySet.iterator();
            while (it4.hasNext()) {
                AbstractC35723f abstractC35723f2 = clientSideAttributes.m106868c().get((String) it4.next());
                AbstractC35723f.ErrorList errorList = abstractC35723f2 instanceof AbstractC35723f.ErrorList ? (AbstractC35723f.ErrorList) abstractC35723f2 : null;
                List<Errors> listM106881b = errorList != null ? errorList.m106881b() : null;
                if (listM106881b != null) {
                    arrayList2.add(listM106881b);
                }
            }
            listM123527n = C41064g.m123538A(arrayList2);
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list = listM123527n;
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            arrayList3.add(dv0.ErrorListItem.INSTANCE.m68206a().m68205b(((Errors) it5.next()).getDescription()).m68204a());
        }
        dv0.ErrorListItem[] errorListItemArr = (dv0.ErrorListItem[]) arrayList3.toArray(new dv0.ErrorListItem[0]);
        dv0.Event eventM68208a = dv0.Event.INSTANCE.m68209a().m68208a();
        dv0.Experience experienceM68210a = dv0.Experience.INSTANCE.m68211a(pageName).m68210a();
        VirtualAgent.a aVarM68218a = dv0.VirtualAgent.INSTANCE.m68218a();
        ConversationContextInput conversationContextInput = this.conversationContextInput;
        VirtualAgent.a aVarM68216b = aVarM68218a.m68216b((conversationContextInput == null || (abstractC46506w0M162106e = conversationContextInput.m162106e()) == null) ? null : abstractC46506w0M162106e.m146515a());
        ConversationContextInput conversationContextInput2 = this.conversationContextInput;
        if (conversationContextInput2 != null && (abstractC46506w0M162107f = conversationContextInput2.m162107f()) != null && (g50VarM146515a = abstractC46506w0M162107f.m146515a()) != null) {
            rawValue = g50VarM146515a.getRawValue();
        }
        return AttachmentFileDownloadFailed.INSTANCE.m68203a(eventM68208a, experienceM68210a).m68202d(aVarM68216b.m68217c(rawValue).m68215a()).m68199a(AdditionalContext.INSTANCE.m68198a().m68197b(UserInterface.INSTANCE.m68214a().m68213b(str).m68212a()).m68196a()).m68201c(errorListItemArr).m68200b();
    }

    /* renamed from: e */
    public final Event m106895e(@NotNull ClientSideAttributes clientSideAttributes, @NotNull String pageName) {
        AbstractC46506w0<g50> abstractC46506w0M162107f;
        g50 g50VarM146515a;
        AbstractC46506w0<String> abstractC46506w0M162106e;
        Intrinsics.checkNotNullParameter(clientSideAttributes, "clientSideAttributes");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Map<String, AbstractC35723f> mapM106868c = clientSideAttributes.m106868c();
        String rawValue = null;
        Set<String> setKeySet = mapM106868c != null ? mapM106868c.keySet() : null;
        String name = "";
        if (setKeySet != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                AbstractC35723f abstractC35723f = clientSideAttributes.m106868c().get((String) it.next());
                if (abstractC35723f instanceof AbstractC35723f.AttachmentFile) {
                    name = ((AbstractC35723f.AttachmentFile) abstractC35723f).getName();
                }
            }
        }
        ev0.Event eventM76452a = ev0.Event.INSTANCE.m76453a().m76452a();
        ev0.Experience experienceM76454a = ev0.Experience.INSTANCE.m76455a(pageName).m76454a();
        VirtualAgent.a aVarM76462a = ev0.VirtualAgent.INSTANCE.m76462a();
        ConversationContextInput conversationContextInput = this.conversationContextInput;
        VirtualAgent.a aVarM76460b = aVarM76462a.m76460b((conversationContextInput == null || (abstractC46506w0M162106e = conversationContextInput.m162106e()) == null) ? null : abstractC46506w0M162106e.m146515a());
        ConversationContextInput conversationContextInput2 = this.conversationContextInput;
        if (conversationContextInput2 != null && (abstractC46506w0M162107f = conversationContextInput2.m162107f()) != null && (g50VarM146515a = abstractC46506w0M162107f.m146515a()) != null) {
            rawValue = g50VarM146515a.getRawValue();
        }
        return AttachmentFileDownloadSubmitted.INSTANCE.m76450a(eventM76452a, experienceM76454a).m76449c(aVarM76460b.m76461c(rawValue).m76459a()).m76447a(ev0.AdditionalContext.INSTANCE.m76446a().m76445b(ev0.UserInterface.INSTANCE.m76458a().m76457b(name).m76456a()).m76444a()).m76448b();
    }

    /* renamed from: f */
    public final Event m106896f(@NotNull ClientSideAttributes clientSideAttributes, @NotNull String pageName) {
        AbstractC46506w0<g50> abstractC46506w0M162107f;
        g50 g50VarM146515a;
        AbstractC46506w0<String> abstractC46506w0M162106e;
        Intrinsics.checkNotNullParameter(clientSideAttributes, "clientSideAttributes");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Map<String, AbstractC35723f> mapM106868c = clientSideAttributes.m106868c();
        String rawValue = null;
        Set<String> setKeySet = mapM106868c != null ? mapM106868c.keySet() : null;
        String name = "";
        if (setKeySet != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                AbstractC35723f abstractC35723f = clientSideAttributes.m106868c().get((String) it.next());
                if (abstractC35723f instanceof AbstractC35723f.AttachmentFile) {
                    name = ((AbstractC35723f.AttachmentFile) abstractC35723f).getName();
                }
            }
        }
        fv0.Event eventM83543a = fv0.Event.INSTANCE.m83544a().m83543a();
        fv0.Experience experienceM83545a = fv0.Experience.INSTANCE.m83546a(pageName).m83545a();
        VirtualAgent.a aVarM83553a = fv0.VirtualAgent.INSTANCE.m83553a();
        ConversationContextInput conversationContextInput = this.conversationContextInput;
        VirtualAgent.a aVarM83551b = aVarM83553a.m83551b((conversationContextInput == null || (abstractC46506w0M162106e = conversationContextInput.m162106e()) == null) ? null : abstractC46506w0M162106e.m146515a());
        ConversationContextInput conversationContextInput2 = this.conversationContextInput;
        if (conversationContextInput2 != null && (abstractC46506w0M162107f = conversationContextInput2.m162107f()) != null && (g50VarM146515a = abstractC46506w0M162107f.m146515a()) != null) {
            rawValue = g50VarM146515a.getRawValue();
        }
        return AttachmentFileDownloadSucceeded.INSTANCE.m83541a(eventM83543a, experienceM83545a).m83540c(aVarM83551b.m83552c(rawValue).m83550a()).m83538a(fv0.AdditionalContext.INSTANCE.m83537a().m83536b(fv0.UserInterface.INSTANCE.m83549a().m83548b(name).m83547a()).m83535a()).m83539b();
    }

    /* renamed from: g */
    public final Event m106897g(@NotNull ClientSideAttributes clientSideAttributes, @NotNull String pageName) {
        String str;
        AbstractC46506w0<g50> abstractC46506w0M162107f;
        g50 g50VarM146515a;
        AbstractC46506w0<String> abstractC46506w0M162106e;
        Intrinsics.checkNotNullParameter(clientSideAttributes, "clientSideAttributes");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Map<String, AbstractC35723f> mapM106868c = clientSideAttributes.m106868c();
        String rawValue = null;
        Set<String> setKeySet = mapM106868c != null ? mapM106868c.keySet() : null;
        if (setKeySet != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                AbstractC35723f abstractC35723f = clientSideAttributes.m106868c().get((String) it.next());
                AbstractC35723f.AttachmentFile attachmentFile = abstractC35723f instanceof AbstractC35723f.AttachmentFile ? (AbstractC35723f.AttachmentFile) abstractC35723f : null;
                String name = attachmentFile != null ? attachmentFile.getName() : null;
                if (name != null) {
                    arrayList.add(name);
                }
            }
            str = (String) CollectionsKt.firstOrNull(arrayList);
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        gv0.Event eventM91829a = gv0.Event.INSTANCE.m91830a().m91829a();
        gv0.Experience experienceM91831a = gv0.Experience.INSTANCE.m91832a(pageName).m91831a();
        VirtualAgent.a aVarM91839a = gv0.VirtualAgent.INSTANCE.m91839a();
        ConversationContextInput conversationContextInput = this.conversationContextInput;
        VirtualAgent.a aVarM91837b = aVarM91839a.m91837b((conversationContextInput == null || (abstractC46506w0M162106e = conversationContextInput.m162106e()) == null) ? null : abstractC46506w0M162106e.m146515a());
        ConversationContextInput conversationContextInput2 = this.conversationContextInput;
        if (conversationContextInput2 != null && (abstractC46506w0M162107f = conversationContextInput2.m162107f()) != null && (g50VarM146515a = abstractC46506w0M162107f.m146515a()) != null) {
            rawValue = g50VarM146515a.getRawValue();
        }
        return AttachmentFilePreviewSelected.INSTANCE.m91827a(eventM91829a, experienceM91831a).m91826c(aVarM91837b.m91838c(rawValue).m91836a()).m91824a(gv0.AdditionalContext.INSTANCE.m91823a().m91822b(gv0.UserInterface.INSTANCE.m91835a().m91834b(str).m91833a()).m91821a()).m91825b();
    }

    /* renamed from: h */
    public final Event m106898h(@NotNull ClientSideAttributes clientSideAttributes, @NotNull String pageName) {
        String str;
        List listM123527n;
        AbstractC46506w0<g50> abstractC46506w0M162107f;
        g50 g50VarM146515a;
        AbstractC46506w0<String> abstractC46506w0M162106e;
        Intrinsics.checkNotNullParameter(clientSideAttributes, "clientSideAttributes");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Map<String, AbstractC35723f> mapM106868c = clientSideAttributes.m106868c();
        String rawValue = null;
        Set<String> setKeySet = mapM106868c != null ? mapM106868c.keySet() : null;
        if (setKeySet != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                AbstractC35723f abstractC35723f = clientSideAttributes.m106868c().get((String) it.next());
                AbstractC35723f.AttachmentFile attachmentFile = abstractC35723f instanceof AbstractC35723f.AttachmentFile ? (AbstractC35723f.AttachmentFile) abstractC35723f : null;
                String name = attachmentFile != null ? attachmentFile.getName() : null;
                if (name != null) {
                    arrayList.add(name);
                }
            }
            str = (String) CollectionsKt.firstOrNull(arrayList);
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        if (setKeySet != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it4 = setKeySet.iterator();
            while (it4.hasNext()) {
                AbstractC35723f abstractC35723f2 = clientSideAttributes.m106868c().get((String) it4.next());
                AbstractC35723f.ErrorList errorList = abstractC35723f2 instanceof AbstractC35723f.ErrorList ? (AbstractC35723f.ErrorList) abstractC35723f2 : null;
                List<Errors> listM106881b = errorList != null ? errorList.m106881b() : null;
                if (listM106881b != null) {
                    arrayList2.add(listM106881b);
                }
            }
            listM123527n = C41064g.m123538A(arrayList2);
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list = listM123527n;
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            arrayList3.add(hv0.ErrorListItem.INSTANCE.m98221a().m98220b(((Errors) it5.next()).getDescription()).m98219a());
        }
        hv0.ErrorListItem[] errorListItemArr = (hv0.ErrorListItem[]) arrayList3.toArray(new hv0.ErrorListItem[0]);
        hv0.Event eventM98223a = hv0.Event.INSTANCE.m98224a().m98223a();
        hv0.Experience experienceM98225a = hv0.Experience.INSTANCE.m98226a(pageName).m98225a();
        VirtualAgent.a aVarM98233a = hv0.VirtualAgent.INSTANCE.m98233a();
        ConversationContextInput conversationContextInput = this.conversationContextInput;
        VirtualAgent.a aVarM98231b = aVarM98233a.m98231b((conversationContextInput == null || (abstractC46506w0M162106e = conversationContextInput.m162106e()) == null) ? null : abstractC46506w0M162106e.m146515a());
        ConversationContextInput conversationContextInput2 = this.conversationContextInput;
        if (conversationContextInput2 != null && (abstractC46506w0M162107f = conversationContextInput2.m162107f()) != null && (g50VarM146515a = abstractC46506w0M162107f.m146515a()) != null) {
            rawValue = g50VarM146515a.getRawValue();
        }
        return AttachmentFileUploadFailed.INSTANCE.m98218a(eventM98223a, experienceM98225a).m98217d(aVarM98231b.m98232c(rawValue).m98230a()).m98214a(hv0.AdditionalContext.INSTANCE.m98213a().m98212b(hv0.UserInterface.INSTANCE.m98229a().m98228b(str).m98227a()).m98211a()).m98216c(errorListItemArr).m98215b();
    }

    /* renamed from: i */
    public final Event m106899i(@NotNull ClientSideAttributes clientSideAttributes, @NotNull String pageName) {
        AbstractC46506w0<g50> abstractC46506w0M162107f;
        g50 g50VarM146515a;
        AbstractC46506w0<String> abstractC46506w0M162106e;
        Intrinsics.checkNotNullParameter(clientSideAttributes, "clientSideAttributes");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Map<String, AbstractC35723f> mapM106868c = clientSideAttributes.m106868c();
        String rawValue = null;
        Set<String> setKeySet = mapM106868c != null ? mapM106868c.keySet() : null;
        String name = "";
        if (setKeySet != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                AbstractC35723f abstractC35723f = clientSideAttributes.m106868c().get((String) it.next());
                if (abstractC35723f instanceof AbstractC35723f.AttachmentFile) {
                    name = ((AbstractC35723f.AttachmentFile) abstractC35723f).getName();
                }
            }
        }
        iv0.Event eventM106692a = iv0.Event.INSTANCE.m106693a().m106692a();
        iv0.Experience experienceM106694a = iv0.Experience.INSTANCE.m106695a(pageName).m106694a();
        VirtualAgent.a aVarM106702a = iv0.VirtualAgent.INSTANCE.m106702a();
        ConversationContextInput conversationContextInput = this.conversationContextInput;
        VirtualAgent.a aVarM106700b = aVarM106702a.m106700b((conversationContextInput == null || (abstractC46506w0M162106e = conversationContextInput.m162106e()) == null) ? null : abstractC46506w0M162106e.m146515a());
        ConversationContextInput conversationContextInput2 = this.conversationContextInput;
        if (conversationContextInput2 != null && (abstractC46506w0M162107f = conversationContextInput2.m162107f()) != null && (g50VarM146515a = abstractC46506w0M162107f.m146515a()) != null) {
            rawValue = g50VarM146515a.getRawValue();
        }
        return AttachmentFileUploadSucceeded.INSTANCE.m106690a(eventM106692a, experienceM106694a).m106689c(aVarM106700b.m106701c(rawValue).m106699a()).m106687a(iv0.AdditionalContext.INSTANCE.m106686a().m106685b(iv0.UserInterface.INSTANCE.m106698a().m106697b(name).m106696a()).m106684a()).m106688b();
    }

    /* renamed from: j */
    public final Event m106900j(@NotNull ClientSideAttributes clientSideAttributes, @NotNull String pageName) {
        List listM123527n;
        AbstractC46506w0<g50> abstractC46506w0M162107f;
        g50 g50VarM146515a;
        AbstractC46506w0<String> abstractC46506w0M162106e;
        Intrinsics.checkNotNullParameter(clientSideAttributes, "clientSideAttributes");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Map<String, AbstractC35723f> mapM106868c = clientSideAttributes.m106868c();
        String rawValue = null;
        Set<String> setKeySet = mapM106868c != null ? mapM106868c.keySet() : null;
        if (setKeySet != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                AbstractC35723f abstractC35723f = clientSideAttributes.m106868c().get((String) it.next());
                AbstractC35723f.ErrorList errorList = abstractC35723f instanceof AbstractC35723f.ErrorList ? (AbstractC35723f.ErrorList) abstractC35723f : null;
                List<Errors> listM106881b = errorList != null ? errorList.m106881b() : null;
                if (listM106881b != null) {
                    arrayList.add(listM106881b);
                }
            }
            listM123527n = C41064g.m123538A(arrayList);
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        List list = listM123527n;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            arrayList2.add(eg1.ErrorListItem.INSTANCE.m73374a().m73373b(((Errors) it4.next()).getDescription()).m73372a());
        }
        eg1.ErrorListItem[] errorListItemArr = (eg1.ErrorListItem[]) arrayList2.toArray(new eg1.ErrorListItem[0]);
        eg1.Event eventM73376a = eg1.Event.INSTANCE.m73377a().m73376a();
        eg1.Experience experienceM73378a = eg1.Experience.INSTANCE.m73379a(pageName).m73378a();
        VirtualAgent.a aVarM73383a = eg1.VirtualAgent.INSTANCE.m73383a();
        ConversationContextInput conversationContextInput = this.conversationContextInput;
        VirtualAgent.a aVarM73381b = aVarM73383a.m73381b((conversationContextInput == null || (abstractC46506w0M162106e = conversationContextInput.m162106e()) == null) ? null : abstractC46506w0M162106e.m146515a());
        ConversationContextInput conversationContextInput2 = this.conversationContextInput;
        if (conversationContextInput2 != null && (abstractC46506w0M162107f = conversationContextInput2.m162107f()) != null && (g50VarM146515a = abstractC46506w0M162107f.m146515a()) != null) {
            rawValue = g50VarM146515a.getRawValue();
        }
        return VirtualAgentOpenedFailed.INSTANCE.m73387a(eventM73376a, experienceM73378a).m73386c(aVarM73381b.m73382c(rawValue).m73380a()).m73385b(errorListItemArr).m73384a();
    }

    /* renamed from: k */
    public final Event m106901k(@NotNull ClientSideAttributes clientSideAttributes, @NotNull String pageName) {
        AbstractC35723f.QuickReply quickReply;
        AbstractC46506w0<g50> abstractC46506w0M162107f;
        g50 g50VarM146515a;
        AbstractC46506w0<String> abstractC46506w0M162106e;
        Intrinsics.checkNotNullParameter(clientSideAttributes, "clientSideAttributes");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Map<String, AbstractC35723f> mapM106868c = clientSideAttributes.m106868c();
        Set<String> setKeySet = mapM106868c != null ? mapM106868c.keySet() : null;
        if (setKeySet != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                AbstractC35723f abstractC35723f = clientSideAttributes.m106868c().get((String) it.next());
                quickReply = abstractC35723f instanceof AbstractC35723f.QuickReply ? (AbstractC35723f.QuickReply) abstractC35723f : null;
                if (quickReply != null) {
                    break;
                }
            }
            quickReply = null;
        } else {
            quickReply = null;
        }
        gg1.Event eventM89313a = gg1.Event.INSTANCE.m89315a().m89314b("virtual_agent.vac_sdui").m89313a();
        gg1.Experience experienceM89316a = gg1.Experience.INSTANCE.m89317a(pageName).m89316a();
        VirtualAgent.a aVarM89326a = gg1.VirtualAgent.INSTANCE.m89326a();
        ConversationContextInput conversationContextInput = this.conversationContextInput;
        VirtualAgent.a aVarM89323b = aVarM89326a.m89323b((conversationContextInput == null || (abstractC46506w0M162106e = conversationContextInput.m162106e()) == null) ? null : abstractC46506w0M162106e.m146515a());
        ConversationContextInput conversationContextInput2 = this.conversationContextInput;
        return VirtualAgentQuickReplyPresented.INSTANCE.m89330a(eventM89313a, experienceM89316a).m89329c(aVarM89323b.m89324c((conversationContextInput2 == null || (abstractC46506w0M162107f = conversationContextInput2.m162107f()) == null || (g50VarM146515a = abstractC46506w0M162107f.m146515a()) == null) ? null : g50VarM146515a.getRawValue()).m89325d(clientSideAttributes.getMessageId()).m89322a()).m89327a(gg1.AdditionalContext.INSTANCE.m89311a().m89310b(gg1.UserInterface.INSTANCE.m89321a().m89319b(quickReply != null ? quickReply.getComponentElementText() : null).m89320c(quickReply != null ? quickReply.getComponentItemCount() : null).m89318a()).m89309a()).m89328b();
    }

    /* renamed from: l */
    public final Event m106902l(@NotNull ClientSideAttributes clientSideAttributes, @NotNull String pageName) {
        AbstractC35723f.QuickReply quickReply;
        AbstractC46506w0<g50> abstractC46506w0M162107f;
        g50 g50VarM146515a;
        AbstractC46506w0<String> abstractC46506w0M162106e;
        Intrinsics.checkNotNullParameter(clientSideAttributes, "clientSideAttributes");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Map<String, AbstractC35723f> mapM106868c = clientSideAttributes.m106868c();
        Set<String> setKeySet = mapM106868c != null ? mapM106868c.keySet() : null;
        if (setKeySet != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                AbstractC35723f abstractC35723f = clientSideAttributes.m106868c().get((String) it.next());
                quickReply = abstractC35723f instanceof AbstractC35723f.QuickReply ? (AbstractC35723f.QuickReply) abstractC35723f : null;
                if (quickReply != null) {
                    break;
                }
            }
            quickReply = null;
        } else {
            quickReply = null;
        }
        hg1.Event eventM94959a = hg1.Event.INSTANCE.m94961a().m94960b("virtual_agent.vac_sdui").m94959a();
        hg1.Experience experienceM94962a = hg1.Experience.INSTANCE.m94963a(pageName).m94962a();
        VirtualAgent.a aVarM94972a = hg1.VirtualAgent.INSTANCE.m94972a();
        ConversationContextInput conversationContextInput = this.conversationContextInput;
        VirtualAgent.a aVarM94969b = aVarM94972a.m94969b((conversationContextInput == null || (abstractC46506w0M162106e = conversationContextInput.m162106e()) == null) ? null : abstractC46506w0M162106e.m146515a());
        ConversationContextInput conversationContextInput2 = this.conversationContextInput;
        return VirtualAgentQuickReplySelected.INSTANCE.m94976a(eventM94959a, experienceM94962a).m94975c(aVarM94969b.m94970c((conversationContextInput2 == null || (abstractC46506w0M162107f = conversationContextInput2.m162107f()) == null || (g50VarM146515a = abstractC46506w0M162107f.m146515a()) == null) ? null : g50VarM146515a.getRawValue()).m94971d(clientSideAttributes.getMessageId()).m94968a()).m94973a(hg1.AdditionalContext.INSTANCE.m94957a().m94956b(hg1.UserInterface.INSTANCE.m94967a().m94965b(quickReply != null ? quickReply.getComponentElementText() : null).m94966c(quickReply != null ? quickReply.getComponentPosition() : null).m94964a()).m94955a()).m94974b();
    }

    /* renamed from: m */
    public final Event m106903m(@NotNull String pageName) {
        AbstractC46506w0<g50> abstractC46506w0M162107f;
        g50 g50VarM146515a;
        AbstractC46506w0<String> abstractC46506w0M162106e;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        ig1.Event eventM101939a = ig1.Event.INSTANCE.m101940a().m101939a();
        ig1.Experience experienceM101941a = ig1.Experience.INSTANCE.m101942a(pageName).m101941a();
        VirtualAgent.a aVarM101946a = ig1.VirtualAgent.INSTANCE.m101946a();
        ConversationContextInput conversationContextInput = this.conversationContextInput;
        String rawValue = null;
        VirtualAgent.a aVarM101944b = aVarM101946a.m101944b((conversationContextInput == null || (abstractC46506w0M162106e = conversationContextInput.m162106e()) == null) ? null : abstractC46506w0M162106e.m146515a());
        ConversationContextInput conversationContextInput2 = this.conversationContextInput;
        if (conversationContextInput2 != null && (abstractC46506w0M162107f = conversationContextInput2.m162107f()) != null && (g50VarM146515a = abstractC46506w0M162107f.m146515a()) != null) {
            rawValue = g50VarM146515a.getRawValue();
        }
        return VirtualAgentReconnectSelected.INSTANCE.m101949a(eventM101939a, experienceM101941a).m101948b(aVarM101944b.m101945c(rawValue).m101943a()).m101947a();
    }
}
