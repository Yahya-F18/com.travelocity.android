package com.expedia.productdetails.template.adapter;

import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qa.C62143e;
import qa.InterfaceC62144f;

/* compiled from: AliasResponseReader.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012(\u0010\u0007\u001a$\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u00050\u0003j\u0002`\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0001H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0001H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u000bJ\u0010\u0010\u0016\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cH\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fH\u0096\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%H\u0096\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(H\u0096\u0001¢\u0006\u0004\b)\u0010*J\u001e\u0010-\u001a\u00020\u001c2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040+H\u0096\u0001¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020(H\u0096\u0001¢\u0006\u0004\b/\u0010*J\u0016\u00101\u001a\b\u0012\u0004\u0012\u0002000+H\u0096\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020(H\u0096\u0001¢\u0006\u0004\b3\u0010*R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u00104R6\u0010\u0007\u001a$\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u00050\u0003j\u0002`\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00105R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u0004068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R(\u00109\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b9\u0010:\u0012\u0004\b>\u0010*\u001a\u0004\b;\u0010\u000e\"\u0004\b<\u0010=R*\u0010?\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b?\u0010:\u0012\u0004\bB\u0010*\u001a\u0004\b@\u0010\u000e\"\u0004\bA\u0010=¨\u0006C"}, m122960d2 = {"Lcom/expedia/productdetails/template/adapter/AliasResponseReader;", "Lqa/f;", "jsonReader", "", "", "Lcom/expedia/productdetails/template/viewmodel/AliasMap;", "Lcom/expedia/productdetails/template/viewmodel/FieldAliasMap;", "aliasMap", "<init>", "(Lqa/f;Ljava/util/Map;)V", "beginObject", "()Lqa/f;", "endObject", "nextName", "()Ljava/lang/String;", "nextString", "Lqa/f$a;", CarouselElement.JSON_PROPERTY_PEEK, "()Lqa/f$a;", "beginArray", "endArray", "", "hasNext", "()Z", "nextBoolean", "", "nextNull", "()Ljava/lang/Void;", "", "nextInt", "()I", "", "nextDouble", "()D", "", "nextLong", "()J", "Lqa/e;", "nextNumber", "()Lqa/e;", "", "skipValue", "()V", "", "names", "selectName", "(Ljava/util/List;)I", "rewind", "", "getPath", "()Ljava/util/List;", "close", "Lqa/f;", "Ljava/util/Map;", "Lkotlin/collections/ArrayDeque;", "classStack", "Lkotlin/collections/ArrayDeque;", "currentClass", "Ljava/lang/String;", "getCurrentClass$product_details_release", "setCurrentClass$product_details_release", "(Ljava/lang/String;)V", "getCurrentClass$product_details_release$annotations", "lastFieldName", "getLastFieldName$product_details_release", "setLastFieldName$product_details_release", "getLastFieldName$product_details_release$annotations", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AliasResponseReader implements InterfaceC62144f {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, Map<String, String>> aliasMap;

    @NotNull
    private final ArrayDeque<String> classStack;

    @NotNull
    private String currentClass;

    @NotNull
    private final InterfaceC62144f jsonReader;
    private String lastFieldName;

    /* JADX WARN: Multi-variable type inference failed */
    public AliasResponseReader(@NotNull InterfaceC62144f jsonReader, @NotNull Map<String, ? extends Map<String, String>> aliasMap) {
        Intrinsics.checkNotNullParameter(jsonReader, "jsonReader");
        Intrinsics.checkNotNullParameter(aliasMap, "aliasMap");
        this.jsonReader = jsonReader;
        this.aliasMap = aliasMap;
        this.classStack = new ArrayDeque<>();
        this.currentClass = "";
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public InterfaceC62144f beginArray() {
        return this.jsonReader.beginArray();
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public InterfaceC62144f beginObject() throws IOException {
        this.jsonReader.beginObject();
        this.classStack.addLast(this.currentClass);
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.jsonReader.close();
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public InterfaceC62144f endArray() {
        return this.jsonReader.endArray();
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public InterfaceC62144f endObject() throws IOException {
        this.jsonReader.endObject();
        String strM123125C = this.classStack.m123125C();
        if (strM123125C == null) {
            strM123125C = "";
        }
        this.currentClass = strM123125C;
        return this;
    }

    @NotNull
    /* renamed from: getCurrentClass$product_details_release, reason: from getter */
    public final String getCurrentClass() {
        return this.currentClass;
    }

    /* renamed from: getLastFieldName$product_details_release, reason: from getter */
    public final String getLastFieldName() {
        return this.lastFieldName;
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public List<Object> getPath() {
        return this.jsonReader.getPath();
    }

    @Override // qa.InterfaceC62144f
    public boolean hasNext() {
        return this.jsonReader.hasNext();
    }

    @Override // qa.InterfaceC62144f
    public boolean nextBoolean() {
        return this.jsonReader.nextBoolean();
    }

    @Override // qa.InterfaceC62144f
    public double nextDouble() {
        return this.jsonReader.nextDouble();
    }

    @Override // qa.InterfaceC62144f
    public int nextInt() {
        return this.jsonReader.nextInt();
    }

    @Override // qa.InterfaceC62144f
    public long nextLong() {
        return this.jsonReader.nextLong();
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public String nextName() throws IOException {
        Map<String, String> map;
        String str;
        String strNextName = this.jsonReader.nextName();
        this.lastFieldName = strNextName;
        return (Intrinsics.m123810e(strNextName, "__typename") || (map = this.aliasMap.get(this.currentClass)) == null || (str = map.get(strNextName)) == null) ? strNextName : str;
    }

    @Override // qa.InterfaceC62144f
    public Void nextNull() {
        return this.jsonReader.nextNull();
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public C62143e nextNumber() {
        return this.jsonReader.nextNumber();
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public String nextString() throws IOException {
        String strNextString = this.jsonReader.nextString();
        if (Intrinsics.m123810e(this.lastFieldName, "__typename")) {
            this.currentClass = strNextString == null ? "" : strNextString;
        }
        return strNextString == null ? "" : strNextString;
    }

    @Override // qa.InterfaceC62144f
    @NotNull
    public InterfaceC62144f.a peek() {
        return this.jsonReader.peek();
    }

    @Override // qa.InterfaceC62144f
    public void rewind() {
        this.jsonReader.rewind();
    }

    @Override // qa.InterfaceC62144f
    public int selectName(@NotNull List<String> names) {
        Intrinsics.checkNotNullParameter(names, "names");
        return this.jsonReader.selectName(names);
    }

    public final void setCurrentClass$product_details_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentClass = str;
    }

    public final void setLastFieldName$product_details_release(String str) {
        this.lastFieldName = str;
    }

    @Override // qa.InterfaceC62144f
    public void skipValue() throws IOException {
        this.jsonReader.skipValue();
    }

    public static /* synthetic */ void getCurrentClass$product_details_release$annotations() {
    }

    public static /* synthetic */ void getLastFieldName$product_details_release$annotations() {
    }
}
