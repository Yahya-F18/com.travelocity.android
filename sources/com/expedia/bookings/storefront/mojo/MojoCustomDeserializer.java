package com.expedia.bookings.storefront.mojo;

import bj3.AbstractC6657h;
import bj3.InterfaceC6667r;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.BadgeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.BottomSheetElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ButtonElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CardContentSectionElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CardElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CenteredSheetElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionalElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingScopeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImpressionElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridItemElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutPositionElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LinkElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStateScopeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.MarkElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ParentElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PositionContextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ProtocolExtension;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.StackElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.StateProperty;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ThemeElement;
import com.fasterxml.jackson.core.JsonProcessingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34822k;
import ij3.AbstractC34823l;
import ij3.C34830s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vj3.C77881s;

/* compiled from: MojoCustomDeserializer.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR$\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001a0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010 R(\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010 ¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/storefront/mojo/MojoCustomDeserializer;", "Lij3/k;", "Lcom/expediagroup/ui/platform/mojo/protocol/model/Element;", "Lij3/s;", "objectMapper", "<init>", "(Lij3/s;)V", "Lij3/l;", "node", "", "responseKey", "parseElement", "(Lij3/l;Ljava/lang/String;)Lcom/expediagroup/ui/platform/mojo/protocol/model/Element;", "nodeChilds", "", "parseChilds", "(Lij3/l;Ljava/lang/String;)Ljava/util/List;", "Lbj3/h;", "parser", "Lij3/g;", "ctxt", "deserialize", "(Lbj3/h;Lij3/g;)Lcom/expediagroup/ui/platform/mojo/protocol/model/Element;", ReqResponseLog.KEY_RESPONSE, "getExtractedSheet", "(Ljava/lang/String;)Lcom/expediagroup/ui/platform/mojo/protocol/model/Element;", "Lcom/expediagroup/ui/platform/mojo/protocol/model/StateProperty;", "getExtractedStateProperties", "()Ljava/util/List;", "Lij3/s;", "", "extractedBottomSheets", "Ljava/util/Map;", "", "extractedStateProperties", "Ljava/util/List;", "currentThemeElementMap", "", "Ljava/lang/Class;", "typeMapping", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MojoCustomDeserializer extends AbstractC34822k<Element> {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, Element> currentThemeElementMap;

    @NotNull
    private Map<String, Element> extractedBottomSheets;

    @NotNull
    private final List<StateProperty> extractedStateProperties;

    @NotNull
    private final C34830s objectMapper;

    @NotNull
    private final Map<String, Class<? extends Element>> typeMapping;

    public MojoCustomDeserializer(@NotNull C34830s objectMapper) {
        Intrinsics.checkNotNullParameter(objectMapper, "objectMapper");
        this.objectMapper = objectMapper;
        this.extractedBottomSheets = new LinkedHashMap();
        this.extractedStateProperties = new ArrayList();
        this.currentThemeElementMap = new LinkedHashMap();
        this.typeMapping = C41077t.m123594n(TuplesKt.m122991a("StackElement", StackElement.class), TuplesKt.m122991a("TextElement", TextElement.class), TuplesKt.m122991a("LinkElement", LinkElement.class), TuplesKt.m122991a("CardElement", CardElement.class), TuplesKt.m122991a("ImageElement", ImageElement.class), TuplesKt.m122991a("CarouselElement", CarouselElement.class), TuplesKt.m122991a("IconElement", IconElement.class), TuplesKt.m122991a("SpacingElement", SpacingElement.class), TuplesKt.m122991a("BadgeElement", BadgeElement.class), TuplesKt.m122991a("CardContentSectionElement", CardContentSectionElement.class), TuplesKt.m122991a("HeadingElement", HeadingElement.class), TuplesKt.m122991a("HeadingScopeElement", HeadingScopeElement.class), TuplesKt.m122991a("LayoutGridElement", LayoutGridElement.class), TuplesKt.m122991a("LayoutGridItemElement", LayoutGridItemElement.class), TuplesKt.m122991a("ButtonElement", ButtonElement.class), TuplesKt.m122991a("ImpressionElement", ImpressionElement.class), TuplesKt.m122991a("PositionContextElement", PositionContextElement.class), TuplesKt.m122991a("LayoutPositionElement", LayoutPositionElement.class), TuplesKt.m122991a("TabsElement", TabsElement.class), TuplesKt.m122991a("ListElement", ListElement.class), TuplesKt.m122991a("LayoutFlexElement", LayoutFlexElement.class), TuplesKt.m122991a("LayoutFlexItemElement", LayoutFlexItemElement.class), TuplesKt.m122991a("ThemeElement", ThemeElement.class), TuplesKt.m122991a("LocalStateScopeElement", LocalStateScopeElement.class), TuplesKt.m122991a("ConditionalElement", ConditionalElement.class), TuplesKt.m122991a("BottomSheetElement", BottomSheetElement.class), TuplesKt.m122991a("CenteredSheetElement", CenteredSheetElement.class), TuplesKt.m122991a("ProtocolExtension", ProtocolExtension.class), TuplesKt.m122991a("PillElement", PillElement.class), TuplesKt.m122991a("MarkElement", MarkElement.class), TuplesKt.m122991a("ModuleElement", ModuleElement.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<Element> parseChilds(AbstractC34823l nodeChilds, String responseKey) throws JsonProcessingException, IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        if (nodeChilds != null) {
            for (AbstractC34823l abstractC34823l : nodeChilds) {
                String strMo104067n = abstractC34823l.mo104073u("name").mo104067n();
                if (Intrinsics.m123810e(strMo104067n, "BottomSheetElement")) {
                    Object objM104116P = this.objectMapper.m104116P(abstractC34823l, BottomSheetElement.class);
                    Intrinsics.checkNotNullExpressionValue(objM104116P, "treeToValue(...)");
                    Element element = (BottomSheetElement) objM104116P;
                    if (this.currentThemeElementMap.get(responseKey) != null) {
                        Element element2 = this.currentThemeElementMap.get(responseKey);
                        Intrinsics.m123813h(element2, "null cannot be cast to non-null type com.expediagroup.ui.platform.mojo.protocol.model.ThemeElement");
                        ((ThemeElement) element2).setChildren(C41062e.m123518e(element));
                        Element element3 = this.currentThemeElementMap.get(responseKey);
                        Intrinsics.m123813h(element3, "null cannot be cast to non-null type com.expediagroup.ui.platform.mojo.protocol.model.ThemeElement");
                        element = (ThemeElement) element3;
                    }
                    this.extractedBottomSheets.put(responseKey, element);
                } else {
                    if (Intrinsics.m123810e(strMo104067n, "ThemeElement")) {
                        AbstractC34823l abstractC34823lMo104073u = abstractC34823l.mo104073u("children");
                        if (abstractC34823lMo104073u == null) {
                            abstractC34823lMo104073u = null;
                        }
                        if (abstractC34823lMo104073u != null) {
                            Intrinsics.m123813h(abstractC34823l, "null cannot be cast to non-null type com.fasterxml.jackson.databind.node.ObjectNode");
                            ((C77881s) abstractC34823l).m244849J("children", this.objectMapper.m104138u());
                        }
                        this.currentThemeElementMap.put(responseKey, this.objectMapper.m104116P(abstractC34823l, ThemeElement.class));
                        Intrinsics.m123813h(abstractC34823l, "null cannot be cast to non-null type com.fasterxml.jackson.databind.node.ObjectNode");
                        ((C77881s) abstractC34823l).m244849J("children", abstractC34823lMo104073u);
                    }
                    Intrinsics.m123812g(abstractC34823l);
                    arrayList.add(parseElement(abstractC34823l, responseKey));
                    if (Intrinsics.m123810e(strMo104067n, "ThemeElement")) {
                        this.currentThemeElementMap.put(responseKey, null);
                    }
                }
            }
        }
        return arrayList;
    }

    private final Element parseElement(AbstractC34823l node, String responseKey) throws JsonProcessingException, IllegalArgumentException {
        String strMo104067n = node.mo104073u("name").mo104067n();
        if (Intrinsics.m123810e(strMo104067n, "LocalStateScopeElement")) {
            AbstractC34823l abstractC34823lMo104073u = node.mo104073u("properties");
            if (abstractC34823lMo104073u == null) {
                abstractC34823lMo104073u = null;
            }
            if (abstractC34823lMo104073u != null) {
                Iterator<AbstractC34823l> it = abstractC34823lMo104073u.iterator();
                while (it.hasNext()) {
                    Object objM104137t = this.objectMapper.m104137t(it.next(), StateProperty.class);
                    Intrinsics.checkNotNullExpressionValue(objM104137t, "convertValue(...)");
                    this.extractedStateProperties.add((StateProperty) objM104137t);
                }
            }
        }
        Class<? extends Element> cls = this.typeMapping.get(strMo104067n);
        if (cls == null) {
            cls = Element.class;
        }
        AbstractC34823l abstractC34823lMo104073u2 = node.mo104073u("children");
        if (abstractC34823lMo104073u2 == null) {
            abstractC34823lMo104073u2 = null;
        }
        AbstractC34823l abstractC34823l = Intrinsics.m123810e(strMo104067n, "ProtocolExtension") ? null : abstractC34823lMo104073u2;
        List<Element> childs = parseChilds(abstractC34823l, responseKey);
        if (abstractC34823l != null) {
            Intrinsics.m123813h(node, "null cannot be cast to non-null type com.fasterxml.jackson.databind.node.ObjectNode");
            ((C77881s) node).m244849J("children", this.objectMapper.m104138u());
        }
        Object objM104116P = this.objectMapper.m104116P(node, cls);
        Intrinsics.checkNotNullExpressionValue(objM104116P, "treeToValue(...)");
        Element element = (Element) objM104116P;
        if (abstractC34823l != null) {
            ((ParentElement) element).setChildren(childs);
        }
        return element;
    }

    public final Element getExtractedSheet(@NotNull String response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return this.extractedBottomSheets.get(response);
    }

    @NotNull
    public final List<StateProperty> getExtractedStateProperties() {
        return this.extractedStateProperties;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // ij3.AbstractC34822k
    @NotNull
    public Element deserialize(@NotNull AbstractC6657h parser, @NotNull AbstractC34818g ctxt) throws IOException {
        Intrinsics.checkNotNullParameter(parser, "parser");
        Intrinsics.checkNotNullParameter(ctxt, "ctxt");
        Object objM103968R = ctxt.m103968R("responseKey");
        Intrinsics.m123813h(objM103968R, "null cannot be cast to non-null type kotlin.String");
        InterfaceC6667r interfaceC6667rM104107G = new C34830s().m104107G(parser);
        Intrinsics.checkNotNullExpressionValue(interfaceC6667rM104107G, "readTree(...)");
        return parseElement((AbstractC34823l) interfaceC6667rM104107G, (String) objM103968R);
    }
}
