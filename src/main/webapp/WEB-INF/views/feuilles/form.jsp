<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${title}</title>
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
                <h1>${title}</h1>
                <p>${feuille.id == null ? 'Ajouter' : 'Modifier'} une feuille d'examen</p>
            </div>
            <div class="card-body">
                <!-- Messages flash -->
                <c:if test="${not empty success}">
                    <div class="alert alert-success">
                        ✅ ${success}
                    </div>
                </c:if>

                <c:if test="${not empty error}">
                    <div class="alert alert-danger">
                        ❌ ${error}
                    </div>
                </c:if>

                <c:url var="formAction" value="/feuilles/add" />
                <c:if test="${feuille.id != null}">
                    <c:url var="formAction" value="/feuilles/edit/${feuille.id}" />
                </c:if>
                
                <form method="post" action="${formAction}" class="crud-form">
                    
                    <div class="form-group">
                        <label for="candidatId" class="form-label">Candidat</label>
                        <select name="candidatId" id="candidatId" class="form-control" required>
                            <option value="">Sélectionnez un candidat</option>
                            <c:forEach var="candidat" items="${candidats}">
                                <option value="${candidat.id}" ${feuille.candidat.id == candidat.id ? 'selected' : ''}>
                                    ${candidat.nom}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="matiereId" class="form-label">Matière</label>
                        <select name="matiereId" id="matiereId" class="form-control" required>
                            <option value="">Sélectionnez une matière</option>
                            <c:forEach var="matiere" items="${matieres}">
                                <option value="${matiere.id}" ${feuille.matiere.id == matiere.id ? 'selected' : ''}>
                                    ${matiere.nom}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-actions">
                        <button type="submit" class="btn-submit">
                            ${feuille.id == null ? '➕ Ajouter' : '✏️ Mettre à jour'}
                        </button>
                        <a href="${pageContext.request.contextPath}/feuilles" class="btn-cancel">
                            ❌ Annuler
                        </a>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <style>
        .crud-form {
            max-width: 600px;
            margin: 0 auto;
        }

        .form-actions {
            display: flex;
            gap: 15px;
            margin-top: 30px;
            justify-content: center;
        }

        .btn-cancel {
            padding: 20px 30px;
            background: linear-gradient(135deg, var(--gris-futuriste), var(--noir-espace));
            color: var(--blanc-neon);
            border: none;
            border-radius: 15px;
            font-size: 1.2rem;
            font-weight: 700;
            text-transform: uppercase;
            letter-spacing: 2px;
            cursor: pointer;
            text-decoration: none;
            transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
            box-shadow: 0 10px 30px rgba(26, 26, 46, 0.4);
            display: inline-block;
        }

        .btn-cancel:hover {
            transform: translateY(-3px) scale(1.02);
            box-shadow: 0 15px 40px rgba(26, 26, 46, 0.6);
            background: linear-gradient(135deg, var(--noir-espace), var(--gris-futuriste));
        }

        .error-message {
            color: var(--rose-neon);
            font-size: 0.9rem;
            margin-top: 5px;
            display: block;
            text-shadow: 0 0 10px rgba(255, 0, 110, 0.5);
        }

        @media (max-width: 768px) {
            .form-actions {
                flex-direction: column;
            }
            
            .btn-cancel {
                width: 100%;
                text-align: center;
            }
        }
    </style>
</body>
</html>
