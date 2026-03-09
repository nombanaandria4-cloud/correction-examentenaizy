<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Calcul de Note</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <!-- Barre de navigation -->
    <nav class="navbar">
        <div class="nav-container">
            <div class="nav-brand">
                <a href="${pageContext.request.contextPath}/">
                    <span class="nav-logo">🎓</span>
                    <span class="nav-title">Système de Notes</span>
                </a>
            </div>
            <div class="nav-menu">
                <a href="${pageContext.request.contextPath}/notes/calcul" class="nav-item ${pageContext.request.requestURI.contains('notes/calcul') ? 'active' : ''}">
                    🧮 Calcul
                </a>
                <a href="${pageContext.request.contextPath}/candidats" class="nav-item ${pageContext.request.requestURI.contains('candidats') ? 'active' : ''}">
                    👨‍🎓 Candidats
                </a>
                <a href="${pageContext.request.contextPath}/matieres" class="nav-item ${pageContext.request.requestURI.contains('matieres') ? 'active' : ''}">
                    📚 Matières
                </a>
                <a href="${pageContext.request.contextPath}/correcteurs" class="nav-item ${pageContext.request.requestURI.contains('correcteurs') ? 'active' : ''}">
                    👨‍🏫 Correcteurs
                </a>
                <a href="${pageContext.request.contextPath}/notes" class="nav-item ${pageContext.request.requestURI.contains('/notes') && !pageContext.request.requestURI.contains('calcul') ? 'active' : ''}">
                    📝 Notes
                </a>
                <a href="${pageContext.request.contextPath}/feuilles" class="nav-item ${pageContext.request.requestURI.contains('feuilles') ? 'active' : ''}">
                    📄 Feuilles
                </a>
                <a href="${pageContext.request.contextPath}/operateurs" class="nav-item ${pageContext.request.requestURI.contains('operateurs') ? 'active' : ''}">
                    ⚙️ Opérateurs
                </a>
                <a href="${pageContext.request.contextPath}/resolutions" class="nav-item ${pageContext.request.requestURI.contains('resolutions') ? 'active' : ''}">
                    🎯 Résolutions
                </a>
            </div>
        </div>
    </nav>

    <div class="container">
        <div class="card">
            <div class="header">
                <h1>📚 Calcul de Note Finale</h1>
                <p>Système de Correction d'Examen</p>
            </div>
            
            <div class="card-body">
                <!-- Messages d'erreur -->
                <c:if test="${not empty error}">
                    <div class="alert alert-danger">
                        ❌ <c:out value="${error}"/>
                    </div>
                </c:if>

                <!-- Message de succès -->
                <c:if test="${success}">
                    <div class="alert alert-success">
                        ✅ Calcul effectué avec succès !
                    </div>
                </c:if>

                <!-- Résultat -->
                <c:if test="${not empty noteFinale}">
                    <div class="alert alert-info">
                        <h4>📊 Résultat</h4>
                        <p><strong>Note Finale :</strong> 
                           <span class="note-resultat"><c:out value="${noteFinale}"/></span> / 20
                        </p>
                        <p><strong>Élève ID :</strong> <c:out value="${idEleve}"/></p>
                        <p><strong>Matière ID :</strong> <c:out value="${idMatiere}"/></p>
                    </div>
                </c:if>

                <!-- Formulaire -->
                <form action="${pageContext.request.contextPath}/notes/calcul" method="post">
                    <div class="form-group">
                        <label for="idEleve" class="form-label">
                            👤 ID Élève
                        </label>
                        <input type="number" 
                               class="form-control" 
                               id="idEleve" 
                               name="idEleve" 
                               value="${idEleve}"
                               required 
                               min="1"
                               placeholder="Ex: 1">
                    </div>

                    <div class="form-group">
                        <label for="idMatiere" class="form-label">
                            📖 ID Matière
                        </label>
                        <input type="number" 
                               class="form-control" 
                               id="idMatiere" 
                               name="idMatiere" 
                               value="${idMatiere}"
                               required 
                               min="1"
                               placeholder="Ex: 1">
                    </div>
                    
                    <button type="submit" class="btn-submit">
                        🧮 Calculer la Note
                    </button>
                </form>
            </div>
        </div>
    </div>
</body>
</html>
