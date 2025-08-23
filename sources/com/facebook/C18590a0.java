package com.facebook;

import android.os.Handler;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import io.ably.lib.transport.Defaults;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GraphRequestBatch.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0015\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003J\u001bKB\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001d\b\u0016\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0007\"\u00020\u0002¢\u0006\u0004\b\u0005\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b!\u0010 J \u0010\"\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b$\u0010\fJ\r\u0010%\u001a\u00020\r¢\u0006\u0004\b%\u0010\u000fR$\u0010-\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0017\u00106\u001a\u0002018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R0\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u0002072\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u0002078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\fR0\u0010>\u001a\b\u0012\u0004\u0012\u00020\u0010072\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u0010078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b<\u0010:\u001a\u0004\b=\u0010\fR$\u0010B\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u00103\u001a\u0004\b?\u00105\"\u0004\b@\u0010AR$\u0010G\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u00198F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0014\u0010I\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010D¨\u0006L"}, m122960d2 = {"Lcom/facebook/a0;", "Ljava/util/AbstractList;", "Lcom/facebook/GraphRequest;", "", "requests", "<init>", "(Ljava/util/Collection;)V", "", "([Lcom/facebook/GraphRequest;)V", "", "Lcom/facebook/b0;", "m", "()Ljava/util/List;", "Lcom/facebook/z;", "o", "()Lcom/facebook/z;", "Lcom/facebook/a0$a;", "callback", "", "j", "(Lcom/facebook/a0$a;)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "i", "(Lcom/facebook/GraphRequest;)Z", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "b", "(ILcom/facebook/GraphRequest;)V", "clear", "()V", "p", "(I)Lcom/facebook/GraphRequest;", "E", "F", "(ILcom/facebook/GraphRequest;)Lcom/facebook/GraphRequest;", "l", "n", "Landroid/os/Handler;", "d", "Landroid/os/Handler;", "s", "()Landroid/os/Handler;", "G", "(Landroid/os/Handler;)V", "callbackHandler", "e", "I", "timeoutInMilliseconds", "", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "u", "()Ljava/lang/String;", "id", "", "<set-?>", "g", "Ljava/util/List;", Defaults.ABLY_VERSION_PARAM, "h", "t", "callbacks", "q", "setBatchApplicationId", "(Ljava/lang/String;)V", "batchApplicationId", "y", "()I", "setTimeout", "(I)V", "timeout", "w", "size", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.a0 */
/* loaded from: classes7.dex */
public final class C18590a0 extends AbstractList<GraphRequest> {

    /* renamed from: k */
    @NotNull
    public static final AtomicInteger f60500k = new AtomicInteger();

    /* renamed from: d, reason: from kotlin metadata */
    public Handler callbackHandler;

    /* renamed from: e, reason: from kotlin metadata */
    public int timeoutInMilliseconds;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public List<GraphRequest> requests;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public List<a> callbacks;

    /* renamed from: i, reason: from kotlin metadata */
    public String batchApplicationId;

    /* compiled from: GraphRequestBatch.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/facebook/a0$a;", "", "Lcom/facebook/a0;", "batch", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/facebook/a0;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.a0$a */
    public interface a {
        /* renamed from: a */
        void mo48842a(@NotNull C18590a0 batch);
    }

    /* compiled from: GraphRequestBatch.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/facebook/a0$c;", "Lcom/facebook/a0$a;", "Lcom/facebook/a0;", "batch", "", "current", "max", "", "b", "(Lcom/facebook/a0;JJ)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.a0$c */
    public interface c extends a {
        /* renamed from: b */
        void m48843b(@NotNull C18590a0 batch, long current, long max);
    }

    public C18590a0(@NotNull Collection<GraphRequest> requests) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        this.id = String.valueOf(Integer.valueOf(f60500k.incrementAndGet()));
        this.callbacks = new ArrayList();
        this.requests = new ArrayList(requests);
    }

    /* renamed from: A */
    public /* bridge */ int m48819A(GraphRequest graphRequest) {
        return super.indexOf(graphRequest);
    }

    /* renamed from: B */
    public /* bridge */ int m48820B(GraphRequest graphRequest) {
        return super.lastIndexOf(graphRequest);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final /* bridge */ GraphRequest remove(int i14) {
        return m48823E(i14);
    }

    /* renamed from: D */
    public /* bridge */ boolean m48822D(GraphRequest graphRequest) {
        return super.remove(graphRequest);
    }

    @NotNull
    /* renamed from: E */
    public GraphRequest m48823E(int index) {
        return this.requests.remove(index);
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public GraphRequest set(int index, @NotNull GraphRequest element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.requests.set(index, element);
    }

    /* renamed from: G */
    public final void m48825G(Handler handler) {
        this.callbackHandler = handler;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int index, @NotNull GraphRequest element) {
        Intrinsics.checkNotNullParameter(element, "element");
        this.requests.add(index, element);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.requests.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return m48829k((GraphRequest) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean add(@NotNull GraphRequest element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.requests.add(element);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return m48819A((GraphRequest) obj);
        }
        return -1;
    }

    /* renamed from: j */
    public final void m48828j(@NotNull a callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.callbacks.contains(callback)) {
            return;
        }
        this.callbacks.add(callback);
    }

    /* renamed from: k */
    public /* bridge */ boolean m48829k(GraphRequest graphRequest) {
        return super.contains(graphRequest);
    }

    @NotNull
    /* renamed from: l */
    public final List<C18593b0> m48830l() {
        return m48831m();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return m48820B((GraphRequest) obj);
        }
        return -1;
    }

    /* renamed from: m */
    public final List<C18593b0> m48831m() {
        return GraphRequest.INSTANCE.m48771i(this);
    }

    @NotNull
    /* renamed from: n */
    public final AsyncTaskC18753z m48832n() {
        return m48833o();
    }

    /* renamed from: o */
    public final AsyncTaskC18753z m48833o() {
        return GraphRequest.INSTANCE.m48774l(this);
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public GraphRequest get(int index) {
        return this.requests.get(index);
    }

    /* renamed from: q, reason: from getter */
    public final String getBatchApplicationId() {
        return this.batchApplicationId;
    }

    /* renamed from: s, reason: from getter */
    public final Handler getCallbackHandler() {
        return this.callbackHandler;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return m48840w();
    }

    @NotNull
    /* renamed from: t */
    public final List<a> m48837t() {
        return this.callbacks;
    }

    @NotNull
    /* renamed from: u, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: v */
    public final List<GraphRequest> m48839v() {
        return this.requests;
    }

    /* renamed from: w */
    public int m48840w() {
        return this.requests.size();
    }

    /* renamed from: y, reason: from getter */
    public final int getTimeoutInMilliseconds() {
        return this.timeoutInMilliseconds;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof GraphRequest) {
            return m48822D((GraphRequest) obj);
        }
        return false;
    }

    public C18590a0(@NotNull GraphRequest... requests) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        this.id = String.valueOf(Integer.valueOf(f60500k.incrementAndGet()));
        this.callbacks = new ArrayList();
        this.requests = new ArrayList(ArraysKt___ArraysJvmKt.m123146d(requests));
    }
}
